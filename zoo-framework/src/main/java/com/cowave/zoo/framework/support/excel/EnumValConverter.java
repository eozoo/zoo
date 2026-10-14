package com.cowave.zoo.framework.support.excel;

import com.alibaba.excel.converters.Converter;
import com.alibaba.excel.converters.WriteConverterContext;
import com.alibaba.excel.metadata.data.WriteCellData;
import com.cowave.zoo.tools.EnumVal;

/**
 * @author shanhuiming
 */
public class EnumValConverter implements Converter<EnumVal<?>> {

    @Override
    public WriteCellData<String> convertToExcelData(WriteConverterContext<EnumVal<?>> context) {
        EnumVal<?> value = context.getValue();
        return new WriteCellData<>(value == null ? "" : value.getDesc());
    }
}
