package cz.gremic.stockcli;

import java.util.concurrent.TimeUnit;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

import cz.gremic.stockcli.service.StockServiceImpl;

@SpringBootApplication
public class StockcliApplication {

	public static void main(String[] args) {
		SpringApplication.run(StockcliApplication.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(ApplicationContext ctx) {
		return args -> {
			StockServiceImpl stockService = (StockServiceImpl) ctx.getBean(StockServiceImpl.class);
			System.out.println("Getting Stock for SPCX");
			String spacexResp = stockService.getStockPrice("SPCX");
			System.out.println(spacexResp);
			
			System.out.println("Getting Stream prices for GOOGL");
			stockService.getStreamStockPrices("GOOGL");
			
			TimeUnit.SECONDS.sleep(12);
			System.out.println("Main done wainting");
		};
	}

	
	
	

}
