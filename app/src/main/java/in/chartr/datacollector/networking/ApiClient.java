package in.chartr.datacollector.networking;

import java.util.concurrent.TimeUnit;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

class ApiClient {
    private final static String BASE_URL_METRO = "https://dev-dmrc-ticketing-api.delhitransport.in/";

    private static final OkHttpClient.Builder okHttpClientMetro = new OkHttpClient.Builder()
            .readTimeout(60, TimeUnit.SECONDS)
            .connectTimeout(60, TimeUnit.SECONDS)
            .addInterceptor(chain -> {
                String key = "";
//                String key = getMetroKey();
                if (BASE_URL_METRO.contains("dev")) {
                    key = "test";
                }
                Request request = chain.request().newBuilder()
                            .addHeader("x-api-key", key)
                            .build();
//                if (TokenManager.getMetroJwtToken() != null && !TokenManager.getMetroJwtToken().isEmpty()) {
//                    request = chain.request().newBuilder()
//                            .addHeader("x-api-key", key)
//                            .addHeader("Authorization", "Bearer " + TokenManager.getMetroJwtToken())
//                            .build();
//                } else {
//                    request = chain.request().newBuilder()
//                            .addHeader("x-api-key", key)
//                            .build();
//                }

                return chain.proceed(request);
            });

    private static final Retrofit retrofitMetro = new Retrofit.Builder()
            .addConverterFactory(GsonConverterFactory.create())
            .baseUrl(BASE_URL_METRO)
            .client(okHttpClientMetro.build())
            .build();


    static <S> S createServiceMetro(Class<S> serviceClass) {
        return retrofitMetro.create(serviceClass);
    }
}
