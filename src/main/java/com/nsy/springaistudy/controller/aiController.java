package com.nsy.springaistudy.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.zhipu.oapi.ClientV4;
import com.zhipu.oapi.Constants;
import com.zhipu.oapi.service.v4.api.VideosClientApiService;
import com.zhipu.oapi.service.v4.image.CreateImageRequest;
import com.zhipu.oapi.service.v4.image.Image;
import com.zhipu.oapi.service.v4.image.ImageApiResponse;
import com.zhipu.oapi.service.v4.model.*;
import com.zhipu.oapi.service.v4.videos.VideoCreateParams;
import com.zhipu.oapi.service.v4.videos.VideoObject;
import com.zhipu.oapi.service.v4.videos.VideosResponse;
import lombok.extern.slf4j.Slf4j;
import okhttp3.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * @author littercheng
 * @Description TODO
 * @Date 2025/7/15 15:54
 */
@RestController
@RequestMapping("/ai")
@Slf4j
public class aiController {

    @Value("${spring.ai.zhipuai.api-key}")
    private String API_SECRET_KEY;

    private VideosClientApiService videosClientApiService;



    //生成图片
    @GetMapping("/image")
    public String generateImage(@RequestParam String prompt) {
         ClientV4 client = new ClientV4.Builder(API_SECRET_KEY)
                .enableTokenCache()
                 .networkConfig(30, 10, 10, 10, TimeUnit.SECONDS)
                 .connectionPool(new okhttp3.ConnectionPool(8, 1, TimeUnit.SECONDS))
                .build();
        CreateImageRequest createImageRequest = new CreateImageRequest(prompt, Constants.ModelCogView, "1024x1024", null);
        ImageApiResponse response = client.createImage(createImageRequest);
        List<Image> imageList = response.getData().getData();
        return imageList.get(0).getUrl();
    }



    //生成视频
    @GetMapping("/video")
    public String  video(@RequestParam(name = "prompt",defaultValue = "比得兔开小汽车，游走在马路上，脸上的表情充满开心喜悦" ) String prompt)  {
        ClientV4 clientV4 = new ClientV4.Builder(API_SECRET_KEY)
                .enableTokenCache()
                .networkConfig(30, 10, 60, 10, TimeUnit.SECONDS)
                .connectionPool(new okhttp3.ConnectionPool(8, 1, TimeUnit.SECONDS))
                .build();

        OkHttpClient okHttpClient = clientV4.getConfig().getHttpClient();
        videosClientApiService = new VideosClientApiService(okHttpClient,"");
        VideoCreateParams videoCreateParams = VideoCreateParams.builder().build();
        videoCreateParams.setPrompt(prompt);
        videoCreateParams.setModel("cogvideox-2");
        videoCreateParams.setQuality("quality");
        videoCreateParams.setFps(60);
        videoCreateParams.setWithAudio(true);
        videoCreateParams.setSize("1920x1080");
        videoCreateParams.setDuration(10);
        VideosResponse videosResponse =  videosClientApiService.videoGenerations(videoCreateParams).apply(clientV4);
        VideoObject vo = videosResponse.getData();
        log.info("vo = {}",vo);
        if("PROCESSING".equals(vo.getTaskStatus())){
            while(true){
                Request request =  new Request.Builder()
                        .url("https://open.bigmodel.cn/api/paas/v4/async-result/"+vo.getId())
                        .addHeader("Authorization","Bearer "+API_SECRET_KEY)
                        .build();
                Response response = null;
                try {
                    OkHttpClient client = new OkHttpClient();
                    response = client.newCall(request).execute();
                    log.info("response = {}", response);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
                 String result = null;
                 try {
                     result = response.body().string();
                     JSONObject jsonObject = JSON.parseObject(result);
                     if ("SUCCESS".equals(jsonObject.getString("task_status"))) {
                         JSONArray videoUrl = jsonObject.getJSONArray("video_result");
                         JSONObject res = new JSONObject();
                         res.put("url",videoUrl.getJSONObject(0).getString("url"));
                         res.put("cover_image_url",videoUrl.getJSONObject(0).getString("cover_image_url"));
                         log.info("videoUrl = {}", res);
                         return res.toJSONString();
                     }
                 } catch (IOException e) {
                     throw new RuntimeException(e);
                 }

                 try {
                     Thread.sleep(10000);
                 } catch (InterruptedException ex) {
                     throw new RuntimeException(ex);
                 }
             }



//            Request request =  new Request.Builder()
//                        .url("https://open.bigmodel.cn/api/paas/v4/async-result/"+vo.getId())
//                        .addHeader("Authorization","Bearer "+API_SECRET_KEY)
//                        .build();
//                okHttpClient.newCall(request).enqueue(new Callback() {
//                    @Override
//                    public void onFailure(Call call, IOException e) {
//                        log.info("请求失败");
//                    }
//
//                    @Override
//                    public void onResponse(Call call, Response response) throws IOException {
//
//                            String result = response.body().string();
//                            JSONObject jsonObject = JSON.parseObject(result);
//                            if ("SUCCESS".equals(jsonObject.getString("task_status"))) {
//                                JSONArray videoUrl = jsonObject.getJSONArray("video_result");
//                                log.info("videoUrl = {}", videoUrl.getJSONObject(0).getString("url"));
//                                log.info("videoUrl = {}", videoUrl.getJSONObject(0).getString("cover_image_url"));
//                            }else{
//                                log.info("生成失败");
//                            }
//                    }
//                });
        }

        return null;
    }




    //语言模型 https://bigmodel.cn/dev/api/normal-model/glm-4
    //GLM-4 系列提供了复杂推理、超长上下文、极快推理速度等多款模型，适用于多种应用场景。
    @GetMapping("/chat")
    public String chat(@RequestParam(name = "prompt",defaultValue = "张学友是谁") String prompt) {
        ClientV4 client = new ClientV4.Builder(API_SECRET_KEY)
                .enableTokenCache()
                .networkConfig(30, 10, 10, 10, TimeUnit.SECONDS)
                .connectionPool(new okhttp3.ConnectionPool(8, 1, TimeUnit.SECONDS))
                .build();

        List<ChatMessage> messages = new ArrayList<>();
        ChatMessage chatMessage = new ChatMessage(ChatMessageRole.USER.value(), prompt);
        messages.add(chatMessage);

        String requestId = String.format("YourRequestId-d%d", System.currentTimeMillis());
        ChatCompletionRequest chatCompletionRequest = ChatCompletionRequest.builder()
                .model(Constants.ModelChatGLM4)
                .stream(Boolean.FALSE)
                .invokeMethod(Constants.invokeMethod)
                .messages(messages)
                .requestId(requestId)
                .build();
        ModelApiResponse response = client.invokeModelApi(chatCompletionRequest);
       List<Choice> choices = response.getData().getChoices();
       StringBuilder sb = new StringBuilder();
       for(Choice choice : choices){
           sb.append(choice==null?"":choice.getMessage().getContent());
           sb.append("\n");
       }
       log.info("response = {}",sb);

        return sb.toString();
    }

}
