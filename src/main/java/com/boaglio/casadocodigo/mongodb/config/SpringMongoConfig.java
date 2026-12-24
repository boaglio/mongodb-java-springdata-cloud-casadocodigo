package com.boaglio.casadocodigo.mongodb.config;

import java.util.List;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.config.AbstractMongoClientConfiguration;

import com.mongodb.MongoClientSettings;
import com.mongodb.MongoCredential;
import com.mongodb.ServerAddress;

@Configuration
public class SpringMongoConfig extends AbstractMongoClientConfiguration {

	private String host;
	private int port;
	private String db;
	private final String user;
	private final String password;

	public SpringMongoConfig() {

		host = System.getenv("OPENSHIFT_MONGODB_DB_HOST");
		if (host == null) {
			host = "127.0.0.1";
		}
		String sport = System.getenv("OPENSHIFT_MONGODB_DB_PORT");
		db = System.getenv("OPENSHIFT_APP_NAME");
		if (db == null) {
			db = "test";
		}
		user = System.getenv("OPENSHIFT_MONGODB_DB_USERNAME");
		password = System.getenv("OPENSHIFT_MONGODB_DB_PASSWORD");
		if (sport != null) {
			port = Integer.decode(sport);
		} else {
			port = 27017;
		}

	}

	@Override
	public String getDatabaseName() {
		return db;
	}

	@Override
	protected void configureClientSettings(MongoClientSettings.Builder builder) {
		builder.applyToClusterSettings(cluster -> cluster.hosts(List.of(new ServerAddress(host,port))));
		if (user != null) {
			builder.credential(MongoCredential.createCredential(user,db,password.toCharArray()));
		}
	}

}
