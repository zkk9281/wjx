package com.tduck.cloud.form.entity.struct;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @description : 矩阵选择组件结构
 **/
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MatrixSelectSchemaStruct {


    private Table table;

    @Data
    public static class Table {
        private List<Item> rows;
        private List<Item> columns;
    }


    @Data
    public static class Item {
        private String label;
        private String id;
    }
}
