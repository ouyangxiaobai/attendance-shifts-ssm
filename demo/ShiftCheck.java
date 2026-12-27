package edu.hjs.service.impl;
import edu.hjs.mapper.AttendanceMapper;
import edu.hjs.entity.Attendance;
import edu.hjs.util.MTimeUtil;
import java.lang.reflect.Proxy;
public class ShiftCheck extends AttendanceServiceImpl {
    String result;
    void check(String input, String expected) {
        result = "无新增";
        baseMapper = (AttendanceMapper)Proxy.newProxyInstance(getClass().getClassLoader(),
            new Class<?>[]{AttendanceMapper.class}, (p,m,args) -> {
                if (m.getName().equals("selectByNumber")) return null;
                if (!m.getName().equals("insert")) throw new AssertionError(m);
                Attendance a=(Attendance)args[0];
                result=a.getTimeType()+a.getStartType();
                return 1;
            });
        addStartAt(7001,MTimeUtil.stringTimeParse(input));
        System.out.println(input+"  "+result);
        if (!expected.equals(result)) throw new AssertionError(input);
    }
    public static void main(String[] args) {
        ShiftCheck s=new ShiftCheck();
        s.check("08:00:00","无新增");
        s.check("08:00:01","上午正常");
        s.check("08:59:59","上午正常");
        s.check("09:00:00","上午迟到");
        s.check("11:59:59","无新增");
        s.check("14:59:59","下午正常");
        s.check("15:00:00","下午迟到");
        s.check("19:59:59","加班正常");
        s.check("20:00:00","加班迟到");
    }
}
