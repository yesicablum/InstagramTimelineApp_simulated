package com.example.instagramtimelineapp.network;

import com.example.instagramtimelineapp.model.InstagramResponse;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface InstagramEndpoints {

    @GET("users/{user-id}/media/recent/")
    Call<InstagramResponse> getRecentMedia(
            @Path("user-id") String userId,
            @Query("access_token") String accessToken
    );
}
