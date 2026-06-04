package projet.ensa.ma.app.lab22_devel;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private static final int BENCH_LIMIT = 10000000;
    private static final int TEST_FACTORIAL = 10;

    // Native methods
    public native String fetchNativeMessage();
    public native int computeFactorial(int value);
    public native String invertText(String text);
    public native int calculateArraySum(int[] data);
    public native long performNativeLoopSum(int limit);

    static {
        System.loadLibrary("native-lib");
    }

    private TextView txtHeader;
    private TextView txtFactorial;
    private TextView txtReverse;
    private TextView txtBenchmark;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();

        displayHello();
        displayFactorialTests();
        displayReverseDemo();
        displayArrayAndBenchmark();
    }

    private void initViews() {
        txtHeader = findViewById(R.id.tvHello);
        txtFactorial = findViewById(R.id.tvFact);
        txtReverse = findViewById(R.id.tvReverse);
        txtBenchmark = findViewById(R.id.tvArray);
    }

    private void displayHello() {
        txtHeader.setText(
                "JNI Communication\n\n" +
                        fetchNativeMessage()
        );
    }

    private void displayFactorialTests() {

        String result =
                "Factorial Checks\n\n" +
                        TEST_FACTORIAL + "! = " + computeFactorial(TEST_FACTORIAL) + "\n" +
                        "-5 => " + computeFactorial(-5) + " (invalid)\n" +
                        "20 => " + computeFactorial(20) + " (overflow)";

        txtFactorial.setText(result);
    }

    private void displayReverseDemo() {
        txtReverse.setText(
                "String Reverse Test\n\n" +
                        "Input: \"\"\n" +
                        "Output: [" + invertText("") + "]"
        );
    }

    private void displayArrayAndBenchmark() {

        txtBenchmark.setText(
                "Array Test\n\n" +
                        "sum([]) = " + calculateArraySum(new int[]{})
        );

        runPerformanceTest();
    }

    private void runPerformanceTest() {

        long javaResult = 0;

        long javaStart = System.nanoTime();

        for(int i=0; i<BENCH_LIMIT; i++){
            javaResult += i;
        }

        long javaEnd = System.nanoTime();

        long nativeStart = System.nanoTime();
        long cppResult = performNativeLoopSum(BENCH_LIMIT);
        long nativeEnd = System.nanoTime();

        txtBenchmark.append(
                "\n\nPerformance Comparison\n\n" +
                        "Java Sum: " + javaResult +
                        "\nTime: " + (javaEnd-javaStart) + " ns\n\n" +

                        "C++ Sum: " + cppResult +
                        "\nTime: " + (nativeEnd-nativeStart) + " ns"
        );
    }
}