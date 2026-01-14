package cz.gremic.stockcli.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cz.gremic.stokdata.StockReq;
import cz.gremic.stokdata.StockResp;
import cz.gremic.stokdata.StockTradingServiceGrpc;
import io.grpc.Channel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.stub.StreamObserver;

@Service
public class StockServiceImpl {

	@Autowired
	private StockRespStreamObserver stockRespStreamObserver;
	
	
	private StockTradingServiceGrpc.StockTradingServiceBlockingStub blockingStockStub;
	private StockTradingServiceGrpc.StockTradingServiceFutureStub futureStockStub;
	private StockTradingServiceGrpc.StockTradingServiceStub stockStub;
	
	private StockTradingServiceGrpc.StockTradingServiceBlockingStub getBlockingStockStub() {
		if (blockingStockStub == null) {
			Channel channel = ManagedChannelBuilder.forAddress("localhost", 9090).usePlaintext().build();
			blockingStockStub = StockTradingServiceGrpc.newBlockingStub(channel);
		}
		return blockingStockStub;
	}
	
	private StockTradingServiceGrpc.StockTradingServiceFutureStub getFutureStockStub() {
		if (futureStockStub == null) {
			Channel channel = ManagedChannelBuilder.forAddress("localhost", 9090).usePlaintext().build();
			futureStockStub = StockTradingServiceGrpc.newFutureStub(channel);
		}
		return futureStockStub;
	}
	
	private StockTradingServiceGrpc.StockTradingServiceStub getStockStub() {
		if (stockStub == null) {
			Channel channel = ManagedChannelBuilder.forAddress("localhost", 9090).usePlaintext().build();
			stockStub = StockTradingServiceGrpc.newStub(channel);
		}
		return stockStub;
	}
	
	public String getStockPrice(String symbol) {
		StockReq req = StockReq.newBuilder().setSymbol(symbol).build();
		StockResp resp = getBlockingStockStub().getPrice(req);
		return "Stock: " + resp.getSymbol() + " price: " + resp.getPrice() + " time: " + resp.getTimestamp();
	}
	
	
	public void getStreamStockPrices(String symbol) {
		StockReq req = StockReq.newBuilder().setSymbol(symbol).build();
		// main gRPC call
		getStockStub().subscribeStockPriceStream(req, stockRespStreamObserver);
	}
	
	public String getCompactedStockPrices(String symbol) {
		StockReq req = StockReq.newBuilder().setSymbol(symbol).build();
		java.util.Iterator<cz.gremic.stokdata.StockResp> iter = getBlockingStockStub().subscribeStockPriceStream(req);
		StringBuilder sb = new StringBuilder();
		sb.append("Stream for "+symbol+" > ");
		while (iter.hasNext()) {
			StockResp resp = iter.next();
			sb.append(resp.getSymbol() + " price: " + resp.getPrice() + " time: " + resp.getTimestamp() + " ");
		}
		sb.append("stream end");
		return sb.toString();
	}

}
