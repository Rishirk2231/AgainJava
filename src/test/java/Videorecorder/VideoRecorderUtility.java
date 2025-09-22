//package Videorecorder;
//
//import static org.monte.media.FormatKeys.EncodingKey;
//import static org.monte.media.FormatKeys.FrameRateKey;
//import static org.monte.media.FormatKeys.KeyFrameIntervalKey;
//import static org.monte.media.FormatKeys.MIME_AVI;
//import static org.monte.media.FormatKeys.MediaTypeKey;
//import static org.monte.media.FormatKeys.MimeTypeKey;
//import static org.monte.media.VideoFormatKeys.CompressorNameKey;
//import static org.monte.media.VideoFormatKeys.DepthKey;
//import static org.monte.media.VideoFormatKeys.ENCODING_AVI_TECHSMITH_SCREEN;
//import static org.monte.media.VideoFormatKeys.QualityKey;
//
//import java.awt.Dimension;
//import java.awt.GraphicsConfiguration;
//import java.awt.GraphicsEnvironment;
//import java.awt.Rectangle;
//import java.awt.Toolkit;
//import java.io.File;
//import java.text.SimpleDateFormat;
//import java.util.Date;
//
//import org.monte.media.Format;
//import org.monte.media.FormatKeys.MediaType;
//import org.monte.media.math.Rational;
//import org.monte.screenrecorder.ScreenRecorder;
//
//public class VideoRecorderUtility extends ScreenRecorder{
//	
//	public static ScreenRecorder screenRecorder;
//    public static String recordingFolderPath;
//
//    public VideoRecorderUtility(GraphicsConfiguration cfg,
//                                Rectangle captureArea, Format fileFormat,
//                                Format screenFormat, Format mouseFormat,
//                                Format audioFormat, File movieFolder) throws Exception {
//        super(cfg, captureArea, fileFormat, screenFormat, mouseFormat, audioFormat, movieFolder);
//    }
//
//    public static void startRecording(String testName) throws Exception {
//        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
//        recordingFolderPath = "./test-recordings/" + testName + "_" + timestamp;
//        File folder = new File(recordingFolderPath);
//
//        if (!folder.exists()) {
//            folder.mkdirs();
//        }
//
//        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
//        Rectangle captureSize = new Rectangle(0, 0, screenSize.width, screenSize.height);
//
//        GraphicsConfiguration gc = GraphicsEnvironment.getLocalGraphicsEnvironment()
//                .getDefaultScreenDevice().getDefaultConfiguration();
//
//        screenRecorder = new VideoRecorderUtility(gc, captureSize,
//                new Format(MediaTypeKey, MediaType.FILE, MimeTypeKey, MIME_AVI),
//                new Format(MediaTypeKey, MediaType.VIDEO, EncodingKey, ENCODING_AVI_TECHSMITH_SCREEN,
//                        CompressorNameKey, ENCODING_AVI_TECHSMITH_SCREEN,
//                        DepthKey, 24, FrameRateKey, Rational.valueOf(15),
//                        QualityKey, 1.0f,
//                        KeyFrameIntervalKey, 15 * 60),
//                new Format(MediaTypeKey, MediaType.VIDEO, EncodingKey, "black",
//                        FrameRateKey, Rational.valueOf(30)),
//                null, folder);
//        screenRecorder.start();
//    }
//
//    public static void stopRecording() throws Exception {
//        screenRecorder.stop();
//        System.out.println("📹 Recording saved at: " + recordingFolderPath);
//    }
//
//}
