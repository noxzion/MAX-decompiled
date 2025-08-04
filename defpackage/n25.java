package defpackage;

import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.apache.http.HttpStatus;

/* loaded from: classes.dex */
public final class n25 {
    public static final z25[] c;
    public static final z25[][] d;
    public static final HashSet e;
    public final List a;
    public final ByteOrder b;

    static {
        z25[] z25VarArr = {new z25(256, "ImageWidth", 3, 4), new z25(257, "ImageLength", 3, 4), new z25("Make", 271, 2), new z25("Model", 272, 2), new z25("Orientation", 274, 3), new z25("XResolution", 282, 5), new z25("YResolution", 283, 5), new z25("ResolutionUnit", 296, 3), new z25("Software", HttpStatus.SC_USE_PROXY, 2), new z25("DateTime", 306, 2), new z25("YCbCrPositioning", 531, 3), new z25("SubIFDPointer", 330, 4), new z25("ExifIFDPointer", 34665, 4), new z25("GPSInfoIFDPointer", 34853, 4)};
        z25[] z25VarArr2 = {new z25("ExposureTime", 33434, 5), new z25("FNumber", 33437, 5), new z25("ExposureProgram", 34850, 3), new z25("PhotographicSensitivity", 34855, 3), new z25("SensitivityType", 34864, 3), new z25("ExifVersion", 36864, 2), new z25("DateTimeOriginal", 36867, 2), new z25("DateTimeDigitized", 36868, 2), new z25("ComponentsConfiguration", 37121, 7), new z25("ShutterSpeedValue", 37377, 10), new z25("ApertureValue", 37378, 5), new z25("BrightnessValue", 37379, 10), new z25("ExposureBiasValue", 37380, 10), new z25("MaxApertureValue", 37381, 5), new z25("MeteringMode", 37383, 3), new z25("LightSource", 37384, 3), new z25("Flash", 37385, 3), new z25("FocalLength", 37386, 5), new z25("SubSecTime", 37520, 2), new z25("SubSecTimeOriginal", 37521, 2), new z25("SubSecTimeDigitized", 37522, 2), new z25("FlashpixVersion", 40960, 7), new z25("ColorSpace", 40961, 3), new z25(40962, "PixelXDimension", 3, 4), new z25(40963, "PixelYDimension", 3, 4), new z25("InteroperabilityIFDPointer", 40965, 4), new z25("FocalPlaneResolutionUnit", 41488, 3), new z25("SensingMethod", 41495, 3), new z25("FileSource", 41728, 7), new z25("SceneType", 41729, 7), new z25("CustomRendered", 41985, 3), new z25("ExposureMode", 41986, 3), new z25("WhiteBalance", 41987, 3), new z25("SceneCaptureType", 41990, 3), new z25("Contrast", 41992, 3), new z25("Saturation", 41993, 3), new z25("Sharpness", 41994, 3)};
        z25[] z25VarArr3 = {new z25("GPSVersionID", 0, 1), new z25("GPSLatitudeRef", 1, 2), new z25(2, "GPSLatitude", 5, 10), new z25("GPSLongitudeRef", 3, 2), new z25(4, "GPSLongitude", 5, 10), new z25("GPSAltitudeRef", 5, 1), new z25("GPSAltitude", 6, 5), new z25("GPSTimeStamp", 7, 5), new z25("GPSSpeedRef", 12, 2), new z25("GPSTrackRef", 14, 2), new z25("GPSImgDirectionRef", 16, 2), new z25("GPSDestBearingRef", 23, 2), new z25("GPSDestDistanceRef", 25, 2)};
        c = new z25[]{new z25("SubIFDPointer", 330, 4), new z25("ExifIFDPointer", 34665, 4), new z25("GPSInfoIFDPointer", 34853, 4), new z25("InteroperabilityIFDPointer", 40965, 4)};
        d = new z25[][]{z25VarArr, z25VarArr2, z25VarArr3, new z25[]{new z25("InteroperabilityIndex", 1, 2)}};
        e = new HashSet(Arrays.asList("FNumber", "ExposureTime", "GPSTimeStamp"));
    }

    public n25(ByteOrder byteOrder, ArrayList arrayList) {
        e07.p("Malformed attributes list. Number of IFDs mismatch.", arrayList.size() == 4);
        this.b = byteOrder;
        this.a = arrayList;
    }

    public final Map a(int i) {
        e07.l(i, rf0.f(i, "Invalid IFD index: ", ". Index should be between [0, EXIF_TAGS.length] "), 0, 4);
        return (Map) this.a.get(i);
    }
}
