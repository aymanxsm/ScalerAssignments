package Arrays1D;
import com.sun.management.OperatingSystemMXBean;

import java.lang.management.ManagementFactory;

public class CpuLoad {
    public static void main(String[] args) {
        OperatingSystemMXBean bean = (OperatingSystemMXBean) ManagementFactory.getOperatingSystemMXBean();
        long MemorySize = bean.getFreeMemorySize();
        System.out.print("Memory Size of Current System " + MemorySize);
    }
}
