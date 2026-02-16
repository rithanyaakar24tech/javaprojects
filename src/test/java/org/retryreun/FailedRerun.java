package org.retryreun;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class FailedRerun implements IRetryAnalyzer {


	int min = 0, max = 3;
	@Override
	public boolean retry(ITestResult result) { 
		if(min<max) {
			min++;
			return true;
			
		
		}
	
	return false;
}
}
