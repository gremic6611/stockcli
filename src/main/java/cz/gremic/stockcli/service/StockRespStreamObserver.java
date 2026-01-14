package cz.gremic.stockcli.service;

import org.springframework.stereotype.Service;

import cz.gremic.stokdata.StockResp;
import io.grpc.stub.StreamObserver;

@Service
public class StockRespStreamObserver implements StreamObserver<StockResp> {

	@Override
	public void onNext(StockResp value) {
		System.out.println("Trace "+value.getSymbol() + " price: " + value.getPrice() + " time: " + value.getTimestamp() + " ");
	}

	@Override
	public void onError(Throwable t) {
		System.out.println("ERROR resp! "+t.getMessage());
	}

	@Override
	public void onCompleted() {
		System.out.println("stream end");
	}
}
