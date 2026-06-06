import com.xiaoxin.day2.VisaApplication;
import com.xiaoxin.day3.VisaService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

public class VisaServiceTest {

    @Test
    void shouldCountStudentVisaCorrectly(){
        List<VisaApplication> list = List.of(
                new VisaApplication("xiao xin", "STUDENT", 10),
                new VisaApplication("HEPO", "STUDENT", 20),
                new VisaApplication("JEJUE", "STUDENT", 16),
                new VisaApplication("hupo", "WORK", 8),
                new VisaApplication("fan piao", "WORK", 30)
        );
        assertEquals(3, VisaService.countStudentVisas(list));
    }

    @Test
    void testNullList() {
        VisaService.countStudentVisas(null); // 你的程序会崩溃吗？
    }
}
