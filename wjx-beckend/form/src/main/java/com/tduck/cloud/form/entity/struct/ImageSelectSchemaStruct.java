package com.tduck.cloud.form.entity.struct;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @description : 选项结构
 **/
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ImageSelectSchemaStruct extends OptionSchemaStruct{

    private boolean multiple;


}
