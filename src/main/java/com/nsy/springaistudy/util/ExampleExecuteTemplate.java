
package com.nsy.springaistudy.util;


import com.nsy.springaistudy.service.api.ExampleService;

import java.sql.SQLException;

public final class ExampleExecuteTemplate {

    public static void run(final ExampleService exampleService) throws SQLException {
        try {
            exampleService.initEnvironment();
            exampleService.processSuccess();
        } finally {
            exampleService.cleanEnvironment();
        }
    }
}
