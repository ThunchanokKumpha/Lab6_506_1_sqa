package sqa.test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import sqa.main.TVPlan;

class EedtTest {
	
//ธัญชนก กุมภะ 663380506-1
	    static Stream<Arguments> provideTVPlans() {
	    	 return Stream.of(
	    		        // Package, offline, live, discount, expectedPrice
	    		        Arguments.of(TVPlan.TVPackage.STANDARD, true,  true,  true,  300),
	    		        Arguments.of(TVPlan.TVPackage.STANDARD, true,  true,  false, 350),
	    		        Arguments.of(TVPlan.TVPackage.STANDARD, true,  false, true,  200),
	    		        Arguments.of(TVPlan.TVPackage.STANDARD, true,  false, false, 250),
	    		        Arguments.of(TVPlan.TVPackage.STANDARD, false, true,  true,  200),
	    		        Arguments.of(TVPlan.TVPackage.STANDARD, false, true,  false, 250),
	    		        Arguments.of(TVPlan.TVPackage.STANDARD, false, false, true,  100),
	    		        Arguments.of(TVPlan.TVPackage.STANDARD, false, false, false, 150),

	    		        Arguments.of(TVPlan.TVPackage.PREMIUM,  true,  true,  true,  500),
	    		        Arguments.of(TVPlan.TVPackage.PREMIUM,  true,  true,  false, 550),
	    		        Arguments.of(TVPlan.TVPackage.PREMIUM,  true,  false, true,  400),
	    		        Arguments.of(TVPlan.TVPackage.PREMIUM,  true,  false, false, 450),
	    		        Arguments.of(TVPlan.TVPackage.PREMIUM,  false, true,  true,  400),
	    		        Arguments.of(TVPlan.TVPackage.PREMIUM,  false, true,  false, 450),
	    		        Arguments.of(TVPlan.TVPackage.PREMIUM,  false, false, true,  300),
	    		        Arguments.of(TVPlan.TVPackage.PREMIUM,  false, false, false, 350),

	    		        Arguments.of(TVPlan.TVPackage.FAMILY,   true,  true,  true,  600),
	    		        Arguments.of(TVPlan.TVPackage.FAMILY,   true,  true,  false, 650),
	    		        Arguments.of(TVPlan.TVPackage.FAMILY,   true,  false, true,  500),
	    		        Arguments.of(TVPlan.TVPackage.FAMILY,   true,  false, false, 550),
	    		        Arguments.of(TVPlan.TVPackage.FAMILY,   false, true,  true,  500),
	    		        Arguments.of(TVPlan.TVPackage.FAMILY,   false, true,  false, 550),
	    		        Arguments.of(TVPlan.TVPackage.FAMILY,   false, false, true,  400),
	    		        Arguments.of(TVPlan.TVPackage.FAMILY,   false, false, false, 450)
	    			 );   
	    }

	    @ParameterizedTest
	    @MethodSource("provideTVPlans")
	    void testPricePerMonth(TVPlan.TVPackage pack, boolean offline, boolean live, boolean discount, double expected) {
	        TVPlan plan = new TVPlan(offline, live, discount);
	        double actual = plan.pricePerMonth(pack);
	        assertEquals(expected, actual);
	    }
	    
	    
	    
	    
	    static Stream<Arguments> provideTVPlansWithoutPackage() {
	        return Stream.of(
	            Arguments.of(null, false, false, false) // ไม่มี expected price
	        );
	    }
	    
	    @ParameterizedTest
	    @MethodSource("provideTVPlansWithoutPackage")
	    void testPricePerMonth_NoPackage(TVPlan.TVPackage pack, boolean offline, boolean live, boolean discount) {
	        TVPlan plan = new TVPlan(offline, live, discount);

	        assertThrows(NullPointerException.class, () -> {
	            plan.pricePerMonth(pack);
	        });
	    }

	    
	    
	    
	    
	    

}
