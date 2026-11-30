package com.agriconnect.agriconnect.common.config;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("prod")
public class ProdDatabaseCheck {
    public ProdDatabaseCheck(DatabaseSettings db){
        if (db.url().contains("localhost") || db.url().contains("127.0.0.1")){
            throw new IllegalStateException("Prod must not use local database: " + db.url());
        }
    }
}
