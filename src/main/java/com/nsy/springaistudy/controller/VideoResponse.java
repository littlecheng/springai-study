package com.nsy.springaistudy.controller;

import com.zhipu.oapi.service.v4.videos.VideoResult;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.Map;

/**
 * @author littercheng
 * @Description TODO
 * @Date 2025/7/27 18:45
 */
@Data
@Setter
@Getter
public class VideoResponse {

    private String model ;
    private String request_id;
    private String task_status;
    private VideoResult video_result;

    //省略getter和setter方法

     static class VideoResult {
        private String url;
        private String cover_image_url;

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public String getCover_image_url() {
            return cover_image_url;
        }

        public void setCover_image_url(String cover_image_url) {
            this.cover_image_url = cover_image_url;
        }

         @Override
         public String toString() {
             return "VideoResult{" +
                     "url='" + url + '\'' +
                     ", cover_image_url='" + cover_image_url + '\'' +
                     '}';
         }
     }
}
