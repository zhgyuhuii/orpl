package com.groma.models.duojichengmoxing.service.impl;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.duojichengmoxing.model.entity.ZiLeiEntity;
import com.groma.models.duojichengmoxing.service.IZiLeiService;
import java.lang.Long;
import java.lang.Override;
import java.lang.String;
import org.springframework.stereotype.Service;

/**
 * 子类 业务过程服务实现：瞬时过程直接内联原生业务逻辑，@GromaUserCode 保护区重生成时无损保留
 */
@Service
public class ZiLeiServiceImpl implements IZiLeiService {
    @Override
    public boolean fuLei3Procedure(GromaWorldContext ctx, ZiLeiEntity self, String text1) {
        // @GromaUserCode-START ["8BQ5h9pqILpOMumBTGI"]
        // 过程「父类3过程」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["8BQ5h9pqILpOMumBTGI"]

        String text12 = "0";
        String text2 = "0";
        String text3 = "0";
        String text4 = "0";
        String text5 = "0";
        String __out0 = null;
        String __out1 = null;
        String __out2 = null;
        String __out3 = null;
        Long __out4 = null;
         {
            // 赋值（assignment.assign） a = 父类1.成员; 写出: b → 文本1;
            String v0 = null;
            String r = v0;
            __out0 = r;
            text12 = r;
        }
         {
            // 赋值（assignment.assign） a = 本对象.成员; 写出: b → 文本2;
            String v0 = self.getMember();
            String r = v0;
            __out1 = r;
            text2 = r;
        }
         {
            // 赋值（assignment.assign） a = 父类2.成员; 写出: b → 文本3;
            String v0 = null;
            String r = v0;
            __out2 = r;
            text3 = r;
        }
         {
            // 赋值（assignment.assign） a = 父类3.父类3成员; 写出: b → 文本4;
            String v0 = null;
            String r = v0;
            __out3 = r;
            text4 = r;
        }
         {
            // 赋值（assignment.assign） a = 本对象.父类3成员; 写出: b → 文本5;
            long v0 = self.getFuLei3Member();
            long r = v0;
            __out4 = r;
            text5 = String.valueOf(r);
        }
        return true;
    }

    @Override
    public boolean procedure(GromaWorldContext ctx, ZiLeiEntity self) {
        // @GromaUserCode-START ["Tn10lBeXXlJRw39ne0B"]
        // 过程「过程」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["Tn10lBeXXlJRw39ne0B"]

        return true;
    }
}
