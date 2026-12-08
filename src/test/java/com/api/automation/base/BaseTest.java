

package com.api.automation.base;

import org.testng.annotations.BeforeClass;

import com.api.automation.specs.RequestSpecFactory;
import com.api.automation.utils.LoggerUtility;

import io.restassured.specification.RequestSpecification;

public class BaseTest {

    protected RequestSpecification requestSpec;

    @BeforeClass
    public void setUp() {

        requestSpec = RequestSpecFactory.getRequestSpec();

        LoggerUtility.info("Base Test Setup Completed");
    }
}
