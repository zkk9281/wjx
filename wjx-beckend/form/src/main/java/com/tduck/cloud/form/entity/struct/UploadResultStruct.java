package com.tduck.cloud.form.entity.struct;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @description : 上传收集结果
 **/
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UploadResultStruct {

    private String name;
    private String url;
}
