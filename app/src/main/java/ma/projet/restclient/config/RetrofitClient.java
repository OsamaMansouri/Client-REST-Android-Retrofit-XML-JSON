package ma.projet.restclient.config;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.converter.simplexml.SimpleXmlConverterFactory;

/**
 * Singleton Retrofit client configuration class.
 * 
 * This class manages the Retrofit instance with dynamic converter factory selection.
 * It supports switching between JSON (Gson) and XML (SimpleXML) converters based on
 * the requested format. The client is recreated when the format changes.
 * 
 * Note: For Android emulator, use 10.0.2.2 to access localhost (127.0.0.1).
 * 
 * @author Educational Project
 * @version 1.0
 */
public class RetrofitClient {
    /** Singleton Retrofit instance */
    private static Retrofit retrofit = null;
    
    /** Currently active format (JSON or XML) */
    private static String currentFormat = null;
    
    /** Base URL for the REST API server */
    private static final String BASE_URL = "http://10.0.2.2:8082/";

    /**
     * Gets or creates a Retrofit client instance with the specified converter.
     * 
     * The client is cached and reused if the format hasn't changed. If the format
     * changes, a new client instance is created with the appropriate converter factory.
     * 
     * Converter order: Only one converter factory is added at a time. Retrofit uses
     * the first compatible converter for the response type.
     * 
     * @param converterType The format type: "JSON" for GsonConverterFactory or "XML" for SimpleXmlConverterFactory
     * @return Configured Retrofit instance
     */
    public static Retrofit getClient(String converterType) {
        if (retrofit == null || !converterType.equals(currentFormat)) {
            currentFormat = converterType;
            Retrofit.Builder builder = new Retrofit.Builder()
                    .baseUrl(BASE_URL);

            if ("JSON".equals(converterType)) {
                builder.addConverterFactory(GsonConverterFactory.create());
            } else if ("XML".equals(converterType)) {
                builder.addConverterFactory(SimpleXmlConverterFactory.createNonStrict());
            }

            retrofit = builder.build();
        }
        return retrofit;
    }
}