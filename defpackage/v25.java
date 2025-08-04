package defpackage;

import android.content.res.AssetManager;
import android.media.MediaMetadataRetriever;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import org.apache.http.HttpStatus;

/* loaded from: classes.dex */
public final class v25 {
    public static final byte[] A;
    public static final byte[] B;
    public static final byte[] C;
    public static final byte[] D;
    public static final byte[] E;
    public static final byte[] F;
    public static final byte[] G;
    public static final byte[] H;
    public static final byte[] I;
    public static final byte[] J;
    public static final byte[] K;
    public static final byte[] L;
    public static final byte[] M;
    public static final byte[] N;
    public static final byte[] O;
    public static final String[] P;
    public static final int[] Q;
    public static final byte[] R;
    public static final s25 S;
    public static final s25[][] T;
    public static final s25[] U;
    public static final HashMap[] V;
    public static final HashMap[] W;
    public static final HashSet X;
    public static final HashMap Y;
    public static final Charset Z;
    public static final byte[] a0;
    public static final byte[] b0;
    public static final Pattern c0;
    public static final Pattern d0;
    public static final Pattern e0;
    public static final boolean t = Log.isLoggable("ExifInterface", 3);
    public static final int[] u;
    public static final int[] v;
    public static final byte[] w;
    public static final byte[] x;
    public static final byte[] y;
    public static final byte[] z;
    public final String a;
    public final FileDescriptor b;
    public final AssetManager.AssetInputStream c;
    public int d;
    public final HashMap[] e;
    public final HashSet f;
    public ByteOrder g;
    public boolean h;
    public boolean i;
    public boolean j;
    public int k;
    public int l;
    public byte[] m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public boolean s;

    static {
        Arrays.asList(1, 6, 3, 8);
        Arrays.asList(2, 7, 4, 5);
        u = new int[]{8, 8, 8};
        v = new int[]{8};
        w = new byte[]{-1, -40, -1};
        x = new byte[]{102, 116, 121, 112};
        y = new byte[]{109, 105, 102, 49};
        z = new byte[]{104, 101, 105, 99};
        A = new byte[]{79, 76, 89, 77, 80, 0};
        B = new byte[]{79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
        C = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
        D = new byte[]{101, 88, 73, 102};
        E = new byte[]{73, 72, 68, 82};
        F = new byte[]{73, 69, 78, 68};
        G = new byte[]{82, 73, 70, 70};
        H = new byte[]{87, 69, 66, 80};
        I = new byte[]{69, 88, 73, 70};
        J = new byte[]{-99, 1, 42};
        K = "VP8X".getBytes(Charset.defaultCharset());
        L = "VP8L".getBytes(Charset.defaultCharset());
        M = "VP8 ".getBytes(Charset.defaultCharset());
        N = "ANIM".getBytes(Charset.defaultCharset());
        O = "ANMF".getBytes(Charset.defaultCharset());
        P = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        Q = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        R = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        s25[] s25VarArr = {new s25("NewSubfileType", 254, 4), new s25("SubfileType", 255, 4), new s25(256, "ImageWidth", 3, 4), new s25(257, "ImageLength", 3, 4), new s25("BitsPerSample", 258, 3), new s25("Compression", 259, 3), new s25("PhotometricInterpretation", 262, 3), new s25("ImageDescription", 270, 2), new s25("Make", 271, 2), new s25("Model", 272, 2), new s25(273, "StripOffsets", 3, 4), new s25("Orientation", 274, 3), new s25("SamplesPerPixel", 277, 3), new s25(278, "RowsPerStrip", 3, 4), new s25(279, "StripByteCounts", 3, 4), new s25("XResolution", 282, 5), new s25("YResolution", 283, 5), new s25("PlanarConfiguration", 284, 3), new s25("ResolutionUnit", 296, 3), new s25("TransferFunction", HttpStatus.SC_MOVED_PERMANENTLY, 3), new s25("Software", HttpStatus.SC_USE_PROXY, 2), new s25("DateTime", 306, 2), new s25("Artist", 315, 2), new s25("WhitePoint", 318, 5), new s25("PrimaryChromaticities", 319, 5), new s25("SubIFDPointer", 330, 4), new s25("JPEGInterchangeFormat", 513, 4), new s25("JPEGInterchangeFormatLength", 514, 4), new s25("YCbCrCoefficients", 529, 5), new s25("YCbCrSubSampling", 530, 3), new s25("YCbCrPositioning", 531, 3), new s25("ReferenceBlackWhite", 532, 5), new s25("Copyright", 33432, 2), new s25("ExifIFDPointer", 34665, 4), new s25("GPSInfoIFDPointer", 34853, 4), new s25("SensorTopBorder", 4, 4), new s25("SensorLeftBorder", 5, 4), new s25("SensorBottomBorder", 6, 4), new s25("SensorRightBorder", 7, 4), new s25("ISO", 23, 3), new s25("JpgFromRaw", 46, 7), new s25("Xmp", 700, 1)};
        s25[] s25VarArr2 = {new s25("ExposureTime", 33434, 5), new s25("FNumber", 33437, 5), new s25("ExposureProgram", 34850, 3), new s25("SpectralSensitivity", 34852, 2), new s25("PhotographicSensitivity", 34855, 3), new s25("OECF", 34856, 7), new s25("SensitivityType", 34864, 3), new s25("StandardOutputSensitivity", 34865, 4), new s25("RecommendedExposureIndex", 34866, 4), new s25("ISOSpeed", 34867, 4), new s25("ISOSpeedLatitudeyyy", 34868, 4), new s25("ISOSpeedLatitudezzz", 34869, 4), new s25("ExifVersion", 36864, 2), new s25("DateTimeOriginal", 36867, 2), new s25("DateTimeDigitized", 36868, 2), new s25("OffsetTime", 36880, 2), new s25("OffsetTimeOriginal", 36881, 2), new s25("OffsetTimeDigitized", 36882, 2), new s25("ComponentsConfiguration", 37121, 7), new s25("CompressedBitsPerPixel", 37122, 5), new s25("ShutterSpeedValue", 37377, 10), new s25("ApertureValue", 37378, 5), new s25("BrightnessValue", 37379, 10), new s25("ExposureBiasValue", 37380, 10), new s25("MaxApertureValue", 37381, 5), new s25("SubjectDistance", 37382, 5), new s25("MeteringMode", 37383, 3), new s25("LightSource", 37384, 3), new s25("Flash", 37385, 3), new s25("FocalLength", 37386, 5), new s25("SubjectArea", 37396, 3), new s25("MakerNote", 37500, 7), new s25("UserComment", 37510, 7), new s25("SubSecTime", 37520, 2), new s25("SubSecTimeOriginal", 37521, 2), new s25("SubSecTimeDigitized", 37522, 2), new s25("FlashpixVersion", 40960, 7), new s25("ColorSpace", 40961, 3), new s25(40962, "PixelXDimension", 3, 4), new s25(40963, "PixelYDimension", 3, 4), new s25("RelatedSoundFile", 40964, 2), new s25("InteroperabilityIFDPointer", 40965, 4), new s25("FlashEnergy", 41483, 5), new s25("SpatialFrequencyResponse", 41484, 7), new s25("FocalPlaneXResolution", 41486, 5), new s25("FocalPlaneYResolution", 41487, 5), new s25("FocalPlaneResolutionUnit", 41488, 3), new s25("SubjectLocation", 41492, 3), new s25("ExposureIndex", 41493, 5), new s25("SensingMethod", 41495, 3), new s25("FileSource", 41728, 7), new s25("SceneType", 41729, 7), new s25("CFAPattern", 41730, 7), new s25("CustomRendered", 41985, 3), new s25("ExposureMode", 41986, 3), new s25("WhiteBalance", 41987, 3), new s25("DigitalZoomRatio", 41988, 5), new s25("FocalLengthIn35mmFilm", 41989, 3), new s25("SceneCaptureType", 41990, 3), new s25("GainControl", 41991, 3), new s25("Contrast", 41992, 3), new s25("Saturation", 41993, 3), new s25("Sharpness", 41994, 3), new s25("DeviceSettingDescription", 41995, 7), new s25("SubjectDistanceRange", 41996, 3), new s25("ImageUniqueID", 42016, 2), new s25("CameraOwnerName", 42032, 2), new s25("BodySerialNumber", 42033, 2), new s25("LensSpecification", 42034, 5), new s25("LensMake", 42035, 2), new s25("LensModel", 42036, 2), new s25("Gamma", 42240, 5), new s25("DNGVersion", 50706, 1), new s25(50720, "DefaultCropSize", 3, 4)};
        s25[] s25VarArr3 = {new s25("GPSVersionID", 0, 1), new s25("GPSLatitudeRef", 1, 2), new s25(2, "GPSLatitude", 5, 10), new s25("GPSLongitudeRef", 3, 2), new s25(4, "GPSLongitude", 5, 10), new s25("GPSAltitudeRef", 5, 1), new s25("GPSAltitude", 6, 5), new s25("GPSTimeStamp", 7, 5), new s25("GPSSatellites", 8, 2), new s25("GPSStatus", 9, 2), new s25("GPSMeasureMode", 10, 2), new s25("GPSDOP", 11, 5), new s25("GPSSpeedRef", 12, 2), new s25("GPSSpeed", 13, 5), new s25("GPSTrackRef", 14, 2), new s25("GPSTrack", 15, 5), new s25("GPSImgDirectionRef", 16, 2), new s25("GPSImgDirection", 17, 5), new s25("GPSMapDatum", 18, 2), new s25("GPSDestLatitudeRef", 19, 2), new s25("GPSDestLatitude", 20, 5), new s25("GPSDestLongitudeRef", 21, 2), new s25("GPSDestLongitude", 22, 5), new s25("GPSDestBearingRef", 23, 2), new s25("GPSDestBearing", 24, 5), new s25("GPSDestDistanceRef", 25, 2), new s25("GPSDestDistance", 26, 5), new s25("GPSProcessingMethod", 27, 7), new s25("GPSAreaInformation", 28, 7), new s25("GPSDateStamp", 29, 2), new s25("GPSDifferential", 30, 3), new s25("GPSHPositioningError", 31, 5)};
        s25[] s25VarArr4 = {new s25("InteroperabilityIndex", 1, 2)};
        s25[] s25VarArr5 = {new s25("NewSubfileType", 254, 4), new s25("SubfileType", 255, 4), new s25(256, "ThumbnailImageWidth", 3, 4), new s25(257, "ThumbnailImageLength", 3, 4), new s25("BitsPerSample", 258, 3), new s25("Compression", 259, 3), new s25("PhotometricInterpretation", 262, 3), new s25("ImageDescription", 270, 2), new s25("Make", 271, 2), new s25("Model", 272, 2), new s25(273, "StripOffsets", 3, 4), new s25("ThumbnailOrientation", 274, 3), new s25("SamplesPerPixel", 277, 3), new s25(278, "RowsPerStrip", 3, 4), new s25(279, "StripByteCounts", 3, 4), new s25("XResolution", 282, 5), new s25("YResolution", 283, 5), new s25("PlanarConfiguration", 284, 3), new s25("ResolutionUnit", 296, 3), new s25("TransferFunction", HttpStatus.SC_MOVED_PERMANENTLY, 3), new s25("Software", HttpStatus.SC_USE_PROXY, 2), new s25("DateTime", 306, 2), new s25("Artist", 315, 2), new s25("WhitePoint", 318, 5), new s25("PrimaryChromaticities", 319, 5), new s25("SubIFDPointer", 330, 4), new s25("JPEGInterchangeFormat", 513, 4), new s25("JPEGInterchangeFormatLength", 514, 4), new s25("YCbCrCoefficients", 529, 5), new s25("YCbCrSubSampling", 530, 3), new s25("YCbCrPositioning", 531, 3), new s25("ReferenceBlackWhite", 532, 5), new s25("Copyright", 33432, 2), new s25("ExifIFDPointer", 34665, 4), new s25("GPSInfoIFDPointer", 34853, 4), new s25("DNGVersion", 50706, 1), new s25(50720, "DefaultCropSize", 3, 4)};
        S = new s25("StripOffsets", 273, 3);
        T = new s25[][]{s25VarArr, s25VarArr2, s25VarArr3, s25VarArr4, s25VarArr5, s25VarArr, new s25[]{new s25("ThumbnailImage", 256, 7), new s25("CameraSettingsIFDPointer", 8224, 4), new s25("ImageProcessingIFDPointer", 8256, 4)}, new s25[]{new s25("PreviewImageStart", 257, 4), new s25("PreviewImageLength", 258, 4)}, new s25[]{new s25("AspectFrame", 4371, 3)}, new s25[]{new s25("ColorSpace", 55, 3)}};
        U = new s25[]{new s25("SubIFDPointer", 330, 4), new s25("ExifIFDPointer", 34665, 4), new s25("GPSInfoIFDPointer", 34853, 4), new s25("InteroperabilityIFDPointer", 40965, 4), new s25("CameraSettingsIFDPointer", 8224, 1), new s25("ImageProcessingIFDPointer", 8256, 1)};
        V = new HashMap[10];
        W = new HashMap[10];
        X = new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        Y = new HashMap();
        Charset charsetForName = Charset.forName("US-ASCII");
        Z = charsetForName;
        a0 = "Exif\u0000\u0000".getBytes(charsetForName);
        b0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        int i = 0;
        while (true) {
            s25[][] s25VarArr6 = T;
            if (i >= s25VarArr6.length) {
                HashMap map = Y;
                s25[] s25VarArr7 = U;
                map.put(Integer.valueOf(s25VarArr7[0].a), 5);
                map.put(Integer.valueOf(s25VarArr7[1].a), 1);
                map.put(Integer.valueOf(s25VarArr7[2].a), 2);
                map.put(Integer.valueOf(s25VarArr7[3].a), 3);
                map.put(Integer.valueOf(s25VarArr7[4].a), 7);
                map.put(Integer.valueOf(s25VarArr7[5].a), 8);
                Pattern.compile(".*[1-9].*");
                c0 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                d0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                e0 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            V[i] = new HashMap();
            W[i] = new HashMap();
            for (s25 s25Var : s25VarArr6[i]) {
                V[i].put(Integer.valueOf(s25Var.a), s25Var);
                W[i].put(s25Var.b, s25Var);
            }
            i++;
        }
    }

    public v25(String str) throws Throwable {
        boolean z2;
        s25[][] s25VarArr = T;
        this.e = new HashMap[s25VarArr.length];
        this.f = new HashSet(s25VarArr.length);
        this.g = ByteOrder.BIG_ENDIAN;
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        FileInputStream fileInputStream = null;
        this.c = null;
        this.a = str;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                try {
                    w25.c(fileInputStream2.getFD(), 0L, OsConstants.SEEK_CUR);
                    z2 = true;
                } catch (Exception unused) {
                    z2 = false;
                }
                if (z2) {
                    this.b = fileInputStream2.getFD();
                } else {
                    this.b = null;
                }
                t(fileInputStream2);
                pfa.e(fileInputStream2);
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                pfa.e(fileInputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static double b(String str, String str2) {
        try {
            String[] strArrSplit = str.split(",", -1);
            String[] strArrSplit2 = strArrSplit[0].split("/", -1);
            double d = Double.parseDouble(strArrSplit2[0].trim()) / Double.parseDouble(strArrSplit2[1].trim());
            String[] strArrSplit3 = strArrSplit[1].split("/", -1);
            double d2 = Double.parseDouble(strArrSplit3[0].trim()) / Double.parseDouble(strArrSplit3[1].trim());
            String[] strArrSplit4 = strArrSplit[2].split("/", -1);
            double d3 = ((Double.parseDouble(strArrSplit4[0].trim()) / Double.parseDouble(strArrSplit4[1].trim())) / 3600.0d) + (d2 / 60.0d) + d;
            if (!str2.equals("S") && !str2.equals("W")) {
                if (!str2.equals("N") && !str2.equals("E")) {
                    throw new IllegalArgumentException();
                }
                return d3;
            }
            return -d3;
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException unused) {
            throw new IllegalArgumentException();
        }
    }

    public static void c(q25 q25Var, ou0 ou0Var, byte[] bArr, byte[] bArr2) throws IOException {
        while (true) {
            byte[] bArr3 = new byte[4];
            if (q25Var.read(bArr3) != 4) {
                StringBuilder sb = new StringBuilder("Encountered invalid length while copying WebP chunks up tochunk type ");
                Charset charset = Z;
                sb.append(new String(bArr, charset));
                sb.append(bArr2 == null ? "" : " or ".concat(new String(bArr2, charset)));
                throw new IOException(sb.toString());
            }
            int i = q25Var.readInt();
            ou0Var.write(bArr3);
            ou0Var.d(i);
            if (i % 2 == 1) {
                i++;
            }
            pfa.h(q25Var, ou0Var, i);
            if (Arrays.equals(bArr3, bArr)) {
                return;
            }
            if (bArr2 != null && Arrays.equals(bArr3, bArr2)) {
                return;
            }
        }
    }

    public static Pair q(String str) throws NumberFormatException {
        if (str.contains(",")) {
            String[] strArrSplit = str.split(",", -1);
            Pair pairQ = q(strArrSplit[0]);
            if (((Integer) pairQ.first).intValue() == 2) {
                return pairQ;
            }
            for (int i = 1; i < strArrSplit.length; i++) {
                Pair pairQ2 = q(strArrSplit[i]);
                int iIntValue = (((Integer) pairQ2.first).equals(pairQ.first) || ((Integer) pairQ2.second).equals(pairQ.first)) ? ((Integer) pairQ.first).intValue() : -1;
                int iIntValue2 = (((Integer) pairQ.second).intValue() == -1 || !(((Integer) pairQ2.first).equals(pairQ.second) || ((Integer) pairQ2.second).equals(pairQ.second))) ? -1 : ((Integer) pairQ.second).intValue();
                if (iIntValue == -1 && iIntValue2 == -1) {
                    return new Pair(2, -1);
                }
                if (iIntValue == -1) {
                    pairQ = new Pair(Integer.valueOf(iIntValue2), -1);
                } else if (iIntValue2 == -1) {
                    pairQ = new Pair(Integer.valueOf(iIntValue), -1);
                }
            }
            return pairQ;
        }
        if (!str.contains("/")) {
            try {
                try {
                    long j = Long.parseLong(str);
                    return (j < 0 || j > 65535) ? j < 0 ? new Pair(9, -1) : new Pair(4, -1) : new Pair(3, 4);
                } catch (NumberFormatException unused) {
                    Double.parseDouble(str);
                    return new Pair(12, -1);
                }
            } catch (NumberFormatException unused2) {
                return new Pair(2, -1);
            }
        }
        String[] strArrSplit2 = str.split("/", -1);
        if (strArrSplit2.length == 2) {
            try {
                long j2 = (long) Double.parseDouble(strArrSplit2[0]);
                long j3 = (long) Double.parseDouble(strArrSplit2[1]);
                if (j2 >= 0 && j3 >= 0) {
                    if (j2 <= 2147483647L && j3 <= 2147483647L) {
                        return new Pair(10, 5);
                    }
                    return new Pair(5, -1);
                }
                return new Pair(10, -1);
            } catch (NumberFormatException unused3) {
            }
        }
        return new Pair(2, -1);
    }

    public static ByteOrder w(q25 q25Var) throws IOException {
        short s = q25Var.readShort();
        if (s == 18761) {
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s == 19789) {
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s));
    }

    public final void A(int i, String str, String str2) {
        HashMap[] mapArr = this.e;
        if (mapArr[i].isEmpty() || mapArr[i].get(str) == null) {
            return;
        }
        HashMap map = mapArr[i];
        map.put(str2, map.get(str));
        mapArr[i].remove(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00fa A[Catch: all -> 0x010a, Exception -> 0x010d, TryCatch #19 {Exception -> 0x010d, all -> 0x010a, blocks: (B:80:0x00f6, B:82:0x00fa, B:89:0x0118, B:88:0x0110), top: B:128:0x00f6 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0110 A[Catch: all -> 0x010a, Exception -> 0x010d, TryCatch #19 {Exception -> 0x010d, all -> 0x010a, blocks: (B:80:0x00f6, B:82:0x00fa, B:89:0x0118, B:88:0x0110), top: B:128:0x00f6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void B() {
        /*
            Method dump skipped, instructions count: 370
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v25.B():void");
    }

    public final void C(BufferedInputStream bufferedInputStream, BufferedOutputStream bufferedOutputStream) throws IOException {
        if (t) {
            Objects.toString(bufferedInputStream);
            Objects.toString(bufferedOutputStream);
        }
        q25 q25Var = new q25(bufferedInputStream);
        ou0 ou0Var = new ou0(bufferedOutputStream, ByteOrder.BIG_ENDIAN, 1);
        if (q25Var.readByte() != -1) {
            throw new IOException("Invalid marker");
        }
        ou0Var.a(-1);
        if (q25Var.readByte() != -40) {
            throw new IOException("Invalid marker");
        }
        ou0Var.a(-40);
        String strD = d("Xmp");
        HashMap[] mapArr = this.e;
        r25 r25Var = (strD == null || !this.s) ? null : (r25) mapArr[0].remove("Xmp");
        ou0Var.a(-1);
        ou0Var.a(-31);
        K(ou0Var);
        if (r25Var != null) {
            mapArr[0].put("Xmp", r25Var);
        }
        byte[] bArr = new byte[4096];
        while (q25Var.readByte() == -1) {
            byte b = q25Var.readByte();
            if (b == -39 || b == -38) {
                ou0Var.a(-1);
                ou0Var.a(b);
                pfa.i(q25Var, ou0Var);
                return;
            }
            if (b != -31) {
                ou0Var.a(-1);
                ou0Var.a(b);
                int unsignedShort = q25Var.readUnsignedShort();
                ou0Var.g((short) unsignedShort);
                int i = unsignedShort - 2;
                if (i < 0) {
                    throw new IOException("Invalid length");
                }
                while (i > 0) {
                    int i2 = q25Var.read(bArr, 0, Math.min(i, 4096));
                    if (i2 >= 0) {
                        ou0Var.write(bArr, 0, i2);
                        i -= i2;
                    }
                }
            } else {
                int unsignedShort2 = q25Var.readUnsignedShort();
                int i3 = unsignedShort2 - 2;
                if (i3 < 0) {
                    throw new IOException("Invalid length");
                }
                byte[] bArr2 = new byte[6];
                if (i3 >= 6) {
                    if (q25Var.read(bArr2) != 6) {
                        throw new IOException("Invalid exif");
                    }
                    if (Arrays.equals(bArr2, a0)) {
                        q25Var.a(unsignedShort2 - 8);
                    }
                }
                ou0Var.a(-1);
                ou0Var.a(b);
                ou0Var.g((short) unsignedShort2);
                if (i3 >= 6) {
                    i3 = unsignedShort2 - 8;
                    ou0Var.write(bArr2);
                }
                while (i3 > 0) {
                    int i4 = q25Var.read(bArr, 0, Math.min(i3, 4096));
                    if (i4 >= 0) {
                        ou0Var.write(bArr, 0, i4);
                        i3 -= i4;
                    }
                }
            }
        }
        throw new IOException("Invalid marker");
    }

    public final void D(BufferedInputStream bufferedInputStream, BufferedOutputStream bufferedOutputStream) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        if (t) {
            Objects.toString(bufferedInputStream);
            Objects.toString(bufferedOutputStream);
        }
        q25 q25Var = new q25(bufferedInputStream);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        ou0 ou0Var = new ou0(bufferedOutputStream, byteOrder, 1);
        pfa.h(q25Var, ou0Var, C.length);
        if (this.o == 0) {
            int i = q25Var.readInt();
            ou0Var.d(i);
            pfa.h(q25Var, ou0Var, i + 8);
        } else {
            pfa.h(q25Var, ou0Var, (r2 - r7.length) - 8);
            q25Var.a(q25Var.readInt() + 8);
        }
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
        } catch (Throwable th) {
            th = th;
        }
        try {
            ou0 ou0Var2 = new ou0(byteArrayOutputStream, byteOrder, 1);
            K(ou0Var2);
            byte[] byteArray = ((ByteArrayOutputStream) ou0Var2.b).toByteArray();
            ou0Var.write(byteArray);
            CRC32 crc32 = new CRC32();
            crc32.update(byteArray, 4, byteArray.length - 4);
            ou0Var.d((int) crc32.getValue());
            pfa.e(byteArrayOutputStream);
            pfa.i(q25Var, ou0Var);
        } catch (Throwable th2) {
            th = th2;
            byteArrayOutputStream2 = byteArrayOutputStream;
            pfa.e(byteArrayOutputStream2);
            throw th;
        }
    }

    public final void E(BufferedInputStream bufferedInputStream, BufferedOutputStream bufferedOutputStream) throws Throwable {
        ou0 ou0Var;
        int i;
        int i2;
        boolean z2;
        int i3;
        byte[] bArr;
        if (t) {
            Objects.toString(bufferedInputStream);
            Objects.toString(bufferedOutputStream);
        }
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        q25 q25Var = new q25(bufferedInputStream, byteOrder);
        ou0 ou0Var2 = new ou0(bufferedOutputStream, byteOrder, 1);
        byte[] bArr2 = G;
        pfa.h(q25Var, ou0Var2, bArr2.length);
        byte[] bArr3 = H;
        q25Var.a(bArr3.length + 4);
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    ou0 ou0Var3 = new ou0(byteArrayOutputStream2, byteOrder, 1);
                    int i4 = this.o;
                    if (i4 != 0) {
                        pfa.h(q25Var, ou0Var3, (i4 - ((bArr2.length + 4) + bArr3.length)) - 8);
                        q25Var.a(4);
                        int i5 = q25Var.readInt();
                        if (i5 % 2 != 0) {
                            i5++;
                        }
                        q25Var.a(i5);
                        K(ou0Var3);
                    } else {
                        byte[] bArr4 = new byte[4];
                        if (q25Var.read(bArr4) != 4) {
                            throw new IOException("Encountered invalid length while parsing WebP chunk type");
                        }
                        byte[] bArr5 = K;
                        boolean zEquals = Arrays.equals(bArr4, bArr5);
                        byte[] bArr6 = M;
                        byte[] bArr7 = L;
                        if (!zEquals) {
                            if (Arrays.equals(bArr4, bArr6) || Arrays.equals(bArr4, bArr7)) {
                                int i6 = q25Var.readInt();
                                int i7 = i6 % 2 == 1 ? i6 + 1 : i6;
                                byte[] bArr8 = new byte[3];
                                boolean zEquals2 = Arrays.equals(bArr4, bArr6);
                                byte[] bArr9 = J;
                                if (zEquals2) {
                                    q25Var.read(bArr8);
                                    byte[] bArr10 = new byte[3];
                                    ou0Var = ou0Var2;
                                    if (q25Var.read(bArr10) != 3 || !Arrays.equals(bArr9, bArr10)) {
                                        throw new IOException("Encountered error while checking VP8 signature");
                                    }
                                    i = q25Var.readInt();
                                    i2 = (i << 18) >> 18;
                                    i7 -= 10;
                                    i3 = (i << 2) >> 18;
                                    z2 = false;
                                } else {
                                    ou0Var = ou0Var2;
                                    if (!Arrays.equals(bArr4, bArr7)) {
                                        i = 0;
                                        i2 = 0;
                                        z2 = false;
                                        i3 = 0;
                                    } else {
                                        if (q25Var.readByte() != 47) {
                                            throw new IOException("Encountered error while checking VP8L signature");
                                        }
                                        i = q25Var.readInt();
                                        z2 = true;
                                        i2 = (i & 16383) + 1;
                                        i3 = ((i & 268419072) >>> 14) + 1;
                                        if ((i & 268435456) == 0) {
                                            z2 = false;
                                        }
                                        i7 -= 5;
                                    }
                                }
                                ou0Var3.write(bArr5);
                                ou0Var3.d(10);
                                byte[] bArr11 = new byte[10];
                                if (z2) {
                                    bArr11[0] = (byte) (bArr11[0] | 16);
                                }
                                bArr11[0] = (byte) (bArr11[0] | 8);
                                int i8 = i2 - 1;
                                int i9 = i3 - 1;
                                bArr = bArr3;
                                bArr11[4] = (byte) i8;
                                bArr11[5] = (byte) (i8 >> 8);
                                bArr11[6] = (byte) (i8 >> 16);
                                bArr11[7] = (byte) i9;
                                bArr11[8] = (byte) (i9 >> 8);
                                bArr11[9] = (byte) (i9 >> 16);
                                ou0Var3.write(bArr11);
                                ou0Var3.write(bArr4);
                                ou0Var3.d(i6);
                                if (Arrays.equals(bArr4, bArr6)) {
                                    ou0Var3.write(bArr8);
                                    ou0Var3.write(bArr9);
                                    ou0Var3.d(i);
                                } else if (Arrays.equals(bArr4, bArr7)) {
                                    ou0Var3.write(47);
                                    ou0Var3.d(i);
                                }
                                pfa.h(q25Var, ou0Var3, i7);
                                K(ou0Var3);
                            }
                            pfa.i(q25Var, ou0Var3);
                            byte[] bArr12 = bArr;
                            ou0 ou0Var4 = ou0Var;
                            ou0Var4.d(byteArrayOutputStream2.size() + bArr12.length);
                            ou0Var4.write(bArr12);
                            byteArrayOutputStream2.writeTo(ou0Var4);
                            pfa.e(byteArrayOutputStream2);
                        }
                        int i10 = q25Var.readInt();
                        byte[] bArr13 = new byte[i10 % 2 == 1 ? i10 + 1 : i10];
                        q25Var.read(bArr13);
                        byte b = (byte) (bArr13[0] | 8);
                        bArr13[0] = b;
                        boolean z3 = ((b >> 1) & 1) == 1;
                        ou0Var3.write(bArr5);
                        ou0Var3.d(i10);
                        ou0Var3.write(bArr13);
                        if (z3) {
                            c(q25Var, ou0Var3, N, null);
                            while (true) {
                                byte[] bArr14 = new byte[4];
                                bufferedInputStream.read(bArr14);
                                if (!Arrays.equals(bArr14, O)) {
                                    break;
                                }
                                int i11 = q25Var.readInt();
                                ou0Var3.write(bArr14);
                                ou0Var3.d(i11);
                                if (i11 % 2 == 1) {
                                    i11++;
                                }
                                pfa.h(q25Var, ou0Var3, i11);
                            }
                            K(ou0Var3);
                        } else {
                            c(q25Var, ou0Var3, bArr6, bArr7);
                            K(ou0Var3);
                        }
                    }
                    ou0Var = ou0Var2;
                    bArr = bArr3;
                    pfa.i(q25Var, ou0Var3);
                    byte[] bArr122 = bArr;
                    ou0 ou0Var42 = ou0Var;
                    ou0Var42.d(byteArrayOutputStream2.size() + bArr122.length);
                    ou0Var42.write(bArr122);
                    byteArrayOutputStream2.writeTo(ou0Var42);
                    pfa.e(byteArrayOutputStream2);
                } catch (Exception e) {
                    e = e;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    throw new IOException("Failed to save WebP file", e);
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    pfa.e(byteArrayOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0213  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void F(java.lang.String r19, java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 830
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v25.F(java.lang.String, java.lang.String):void");
    }

    public final void G(q25 q25Var) throws IOException {
        r25 r25Var;
        HashMap map = this.e[4];
        r25 r25Var2 = (r25) map.get("Compression");
        if (r25Var2 == null) {
            this.n = 6;
            r(q25Var, map);
            return;
        }
        int iH = r25Var2.h(this.g);
        this.n = iH;
        if (iH != 1) {
            if (iH == 6) {
                r(q25Var, map);
                return;
            } else if (iH != 7) {
                return;
            }
        }
        r25 r25Var3 = (r25) map.get("BitsPerSample");
        if (r25Var3 != null) {
            int[] iArr = (int[]) r25Var3.j(this.g);
            int[] iArr2 = u;
            if (!Arrays.equals(iArr2, iArr)) {
                if (this.d != 3 || (r25Var = (r25) map.get("PhotometricInterpretation")) == null) {
                    return;
                }
                int iH2 = r25Var.h(this.g);
                if ((iH2 != 1 || !Arrays.equals(iArr, v)) && (iH2 != 6 || !Arrays.equals(iArr, iArr2))) {
                    return;
                }
            }
            r25 r25Var4 = (r25) map.get("StripOffsets");
            r25 r25Var5 = (r25) map.get("StripByteCounts");
            if (r25Var4 == null || r25Var5 == null) {
                return;
            }
            long[] jArrG = pfa.g(r25Var4.j(this.g));
            long[] jArrG2 = pfa.g(r25Var5.j(this.g));
            if (jArrG == null || jArrG.length == 0 || jArrG2 == null || jArrG2.length == 0 || jArrG.length != jArrG2.length) {
                return;
            }
            long j = 0;
            for (long j2 : jArrG2) {
                j += j2;
            }
            int i = (int) j;
            byte[] bArr = new byte[i];
            this.j = true;
            this.i = true;
            this.h = true;
            int i2 = 0;
            int i3 = 0;
            for (int i4 = 0; i4 < jArrG.length; i4++) {
                int i5 = (int) jArrG[i4];
                int i6 = (int) jArrG2[i4];
                if (i4 < jArrG.length - 1 && i5 + i6 != jArrG[i4 + 1]) {
                    this.j = false;
                }
                int i7 = i5 - i2;
                if (i7 < 0) {
                    return;
                }
                long j3 = i7;
                if (q25Var.skip(j3) != j3) {
                    return;
                }
                int i8 = i2 + i7;
                byte[] bArr2 = new byte[i6];
                if (q25Var.read(bArr2) != i6) {
                    return;
                }
                i2 = i8 + i6;
                System.arraycopy(bArr2, 0, bArr, i3, i6);
                i3 += i6;
            }
            this.m = bArr;
            if (this.j) {
                this.k = (int) jArrG[0];
                this.l = i;
            }
        }
    }

    public final void H(int i, int i2) {
        HashMap[] mapArr = this.e;
        if (mapArr[i].isEmpty() || mapArr[i2].isEmpty()) {
            return;
        }
        r25 r25Var = (r25) mapArr[i].get("ImageLength");
        r25 r25Var2 = (r25) mapArr[i].get("ImageWidth");
        r25 r25Var3 = (r25) mapArr[i2].get("ImageLength");
        r25 r25Var4 = (r25) mapArr[i2].get("ImageWidth");
        if (r25Var == null || r25Var2 == null || r25Var3 == null || r25Var4 == null) {
            return;
        }
        int iH = r25Var.h(this.g);
        int iH2 = r25Var2.h(this.g);
        int iH3 = r25Var3.h(this.g);
        int iH4 = r25Var4.h(this.g);
        if (iH >= iH3 || iH2 >= iH4) {
            return;
        }
        HashMap map = mapArr[i];
        mapArr[i] = mapArr[i2];
        mapArr[i2] = map;
    }

    public final void I(u25 u25Var, int i) throws IOException {
        r25 r25VarE;
        r25 r25VarE2;
        HashMap[] mapArr = this.e;
        r25 r25Var = (r25) mapArr[i].get("DefaultCropSize");
        r25 r25Var2 = (r25) mapArr[i].get("SensorTopBorder");
        r25 r25Var3 = (r25) mapArr[i].get("SensorLeftBorder");
        r25 r25Var4 = (r25) mapArr[i].get("SensorBottomBorder");
        r25 r25Var5 = (r25) mapArr[i].get("SensorRightBorder");
        if (r25Var != null) {
            if (r25Var.a == 5) {
                t25[] t25VarArr = (t25[]) r25Var.j(this.g);
                if (t25VarArr == null || t25VarArr.length != 2) {
                    Arrays.toString(t25VarArr);
                    return;
                }
                r25VarE = r25.d(new t25[]{t25VarArr[0]}, this.g);
                r25VarE2 = r25.d(new t25[]{t25VarArr[1]}, this.g);
            } else {
                int[] iArr = (int[]) r25Var.j(this.g);
                if (iArr == null || iArr.length != 2) {
                    Arrays.toString(iArr);
                    return;
                } else {
                    r25VarE = r25.e(iArr[0], this.g);
                    r25VarE2 = r25.e(iArr[1], this.g);
                }
            }
            mapArr[i].put("ImageWidth", r25VarE);
            mapArr[i].put("ImageLength", r25VarE2);
            return;
        }
        if (r25Var2 != null && r25Var3 != null && r25Var4 != null && r25Var5 != null) {
            int iH = r25Var2.h(this.g);
            int iH2 = r25Var4.h(this.g);
            int iH3 = r25Var5.h(this.g);
            int iH4 = r25Var3.h(this.g);
            if (iH2 <= iH || iH3 <= iH4) {
                return;
            }
            r25 r25VarE3 = r25.e(iH2 - iH, this.g);
            r25 r25VarE4 = r25.e(iH3 - iH4, this.g);
            mapArr[i].put("ImageLength", r25VarE3);
            mapArr[i].put("ImageWidth", r25VarE4);
            return;
        }
        r25 r25Var6 = (r25) mapArr[i].get("ImageLength");
        r25 r25Var7 = (r25) mapArr[i].get("ImageWidth");
        if (r25Var6 == null || r25Var7 == null) {
            r25 r25Var8 = (r25) mapArr[i].get("JPEGInterchangeFormat");
            r25 r25Var9 = (r25) mapArr[i].get("JPEGInterchangeFormatLength");
            if (r25Var8 == null || r25Var9 == null) {
                return;
            }
            int iH5 = r25Var8.h(this.g);
            int iH6 = r25Var8.h(this.g);
            u25Var.d(iH5);
            byte[] bArr = new byte[iH6];
            u25Var.read(bArr);
            h(new q25(bArr), iH5, i);
        }
    }

    public final void J() {
        H(0, 5);
        H(0, 4);
        H(5, 4);
        HashMap[] mapArr = this.e;
        r25 r25Var = (r25) mapArr[1].get("PixelXDimension");
        r25 r25Var2 = (r25) mapArr[1].get("PixelYDimension");
        if (r25Var != null && r25Var2 != null) {
            mapArr[0].put("ImageWidth", r25Var);
            mapArr[0].put("ImageLength", r25Var2);
        }
        if (mapArr[4].isEmpty() && s(mapArr[5])) {
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap();
        }
        s(mapArr[4]);
        A(0, "ThumbnailOrientation", "Orientation");
        A(0, "ThumbnailImageLength", "ImageLength");
        A(0, "ThumbnailImageWidth", "ImageWidth");
        A(5, "ThumbnailOrientation", "Orientation");
        A(5, "ThumbnailImageLength", "ImageLength");
        A(5, "ThumbnailImageWidth", "ImageWidth");
        A(4, "Orientation", "ThumbnailOrientation");
        A(4, "ImageLength", "ThumbnailImageLength");
        A(4, "ImageWidth", "ThumbnailImageWidth");
    }

    public final void K(ou0 ou0Var) throws IOException {
        HashMap[] mapArr;
        int[] iArr;
        Object[] objArr;
        s25[][] s25VarArr = T;
        int[] iArr2 = new int[s25VarArr.length];
        int[] iArr3 = new int[s25VarArr.length];
        s25[] s25VarArr2 = U;
        for (s25 s25Var : s25VarArr2) {
            z(s25Var.b);
        }
        if (this.h) {
            if (this.i) {
                z("StripOffsets");
                z("StripByteCounts");
            } else {
                z("JPEGInterchangeFormat");
                z("JPEGInterchangeFormatLength");
            }
        }
        int i = 0;
        while (true) {
            int length = s25VarArr.length;
            mapArr = this.e;
            if (i >= length) {
                break;
            }
            Object[] array = mapArr[i].entrySet().toArray();
            int length2 = array.length;
            int i2 = 0;
            while (i2 < length2) {
                Map.Entry entry = (Map.Entry) array[i2];
                if (entry.getValue() == null) {
                    objArr = array;
                    mapArr[i].remove(entry.getKey());
                } else {
                    objArr = array;
                }
                i2++;
                array = objArr;
            }
            i++;
        }
        if (!mapArr[1].isEmpty()) {
            mapArr[0].put(s25VarArr2[1].b, r25.b(0L, this.g));
        }
        if (!mapArr[2].isEmpty()) {
            mapArr[0].put(s25VarArr2[2].b, r25.b(0L, this.g));
        }
        if (!mapArr[3].isEmpty()) {
            mapArr[1].put(s25VarArr2[3].b, r25.b(0L, this.g));
        }
        if (this.h) {
            if (this.i) {
                mapArr[4].put("StripOffsets", r25.e(0, this.g));
                mapArr[4].put("StripByteCounts", r25.e(this.l, this.g));
            } else {
                mapArr[4].put("JPEGInterchangeFormat", r25.b(0L, this.g));
                mapArr[4].put("JPEGInterchangeFormatLength", r25.b(this.l, this.g));
            }
        }
        int i3 = 0;
        while (true) {
            int length3 = s25VarArr.length;
            iArr = Q;
            if (i3 >= length3) {
                break;
            }
            Iterator it = mapArr[i3].entrySet().iterator();
            int i4 = 0;
            while (it.hasNext()) {
                r25 r25Var = (r25) ((Map.Entry) it.next()).getValue();
                r25Var.getClass();
                int i5 = iArr[r25Var.a] * r25Var.b;
                if (i5 > 4) {
                    i4 += i5;
                }
            }
            iArr3[i3] = iArr3[i3] + i4;
            i3++;
        }
        int size = 8;
        for (int i6 = 0; i6 < s25VarArr.length; i6++) {
            if (!mapArr[i6].isEmpty()) {
                iArr2[i6] = size;
                size = (mapArr[i6].size() * 12) + 6 + iArr3[i6] + size;
            }
        }
        if (this.h) {
            if (this.i) {
                mapArr[4].put("StripOffsets", r25.e(size, this.g));
            } else {
                mapArr[4].put("JPEGInterchangeFormat", r25.b(size, this.g));
            }
            this.k = size;
            size += this.l;
        }
        if (this.d == 4) {
            size += 8;
        }
        if (t) {
            for (int i7 = 0; i7 < s25VarArr.length; i7++) {
                String.format("index: %d, offsets: %d, tag count: %d, data sizes: %d, total size: %d", Integer.valueOf(i7), Integer.valueOf(iArr2[i7]), Integer.valueOf(mapArr[i7].size()), Integer.valueOf(iArr3[i7]), Integer.valueOf(size));
            }
        }
        if (!mapArr[1].isEmpty()) {
            mapArr[0].put(s25VarArr2[1].b, r25.b(iArr2[1], this.g));
        }
        if (!mapArr[2].isEmpty()) {
            mapArr[0].put(s25VarArr2[2].b, r25.b(iArr2[2], this.g));
        }
        if (!mapArr[3].isEmpty()) {
            mapArr[1].put(s25VarArr2[3].b, r25.b(iArr2[3], this.g));
        }
        int i8 = this.d;
        if (i8 == 4) {
            ou0Var.g((short) size);
            ou0Var.write(a0);
        } else if (i8 == 13) {
            ou0Var.d(size);
            ou0Var.write(D);
        } else if (i8 == 14) {
            ou0Var.write(I);
            ou0Var.d(size);
        }
        ou0Var.g(this.g == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        ou0Var.c = this.g;
        ou0Var.g((short) 42);
        ou0Var.d((int) 8);
        for (int i9 = 0; i9 < s25VarArr.length; i9++) {
            if (!mapArr[i9].isEmpty()) {
                ou0Var.g((short) mapArr[i9].size());
                int size2 = (mapArr[i9].size() * 12) + iArr2[i9] + 2 + 4;
                for (Map.Entry entry2 : mapArr[i9].entrySet()) {
                    int i10 = ((s25) W[i9].get(entry2.getKey())).a;
                    r25 r25Var2 = (r25) entry2.getValue();
                    r25Var2.getClass();
                    int i11 = r25Var2.a;
                    int i12 = iArr[i11];
                    int i13 = r25Var2.b;
                    int i14 = i12 * i13;
                    ou0Var.g((short) i10);
                    ou0Var.g((short) i11);
                    ou0Var.d(i13);
                    if (i14 > 4) {
                        ou0Var.d(size2);
                        size2 += i14;
                    } else {
                        ou0Var.write(r25Var2.d);
                        if (i14 < 4) {
                            while (i14 < 4) {
                                ou0Var.a(0);
                                i14++;
                            }
                        }
                    }
                }
                if (i9 != 0 || mapArr[4].isEmpty()) {
                    ou0Var.d((int) 0);
                } else {
                    ou0Var.d(iArr2[4]);
                }
                Iterator it2 = mapArr[i9].entrySet().iterator();
                while (it2.hasNext()) {
                    byte[] bArr = ((r25) ((Map.Entry) it2.next()).getValue()).d;
                    if (bArr.length > 4) {
                        ou0Var.write(bArr, 0, bArr.length);
                    }
                }
            }
        }
        if (this.h) {
            ou0Var.write(o());
        }
        if (this.d == 14 && size % 2 == 1) {
            ou0Var.a(0);
        }
        ou0Var.c = ByteOrder.BIG_ENDIAN;
    }

    public final void a() {
        String strD = d("DateTimeOriginal");
        HashMap[] mapArr = this.e;
        if (strD != null && d("DateTime") == null) {
            mapArr[0].put("DateTime", r25.a(strD));
        }
        if (d("ImageWidth") == null) {
            mapArr[0].put("ImageWidth", r25.b(0L, this.g));
        }
        if (d("ImageLength") == null) {
            mapArr[0].put("ImageLength", r25.b(0L, this.g));
        }
        if (d("Orientation") == null) {
            mapArr[0].put("Orientation", r25.b(0L, this.g));
        }
        if (d("LightSource") == null) {
            mapArr[1].put("LightSource", r25.b(0L, this.g));
        }
    }

    public final String d(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        r25 r25VarF = f(str);
        if (r25VarF != null) {
            if (!X.contains(str)) {
                return r25VarF.i(this.g);
            }
            if (str.equals("GPSTimeStamp")) {
                int i = r25VarF.a;
                if (i != 5 && i != 10) {
                    return null;
                }
                t25[] t25VarArr = (t25[]) r25VarF.j(this.g);
                if (t25VarArr == null || t25VarArr.length != 3) {
                    Arrays.toString(t25VarArr);
                    return null;
                }
                t25 t25Var = t25VarArr[0];
                Integer numValueOf = Integer.valueOf((int) (t25Var.a / t25Var.b));
                t25 t25Var2 = t25VarArr[1];
                Integer numValueOf2 = Integer.valueOf((int) (t25Var2.a / t25Var2.b));
                t25 t25Var3 = t25VarArr[2];
                return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (t25Var3.a / t25Var3.b)));
            }
            try {
                return Double.toString(r25VarF.g(this.g));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public final int e(int i, String str) {
        r25 r25VarF = f(str);
        if (r25VarF == null) {
            return i;
        }
        try {
            return r25VarF.h(this.g);
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public final r25 f(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ("ISOSpeedRatings".equals(str)) {
            str = "PhotographicSensitivity";
        }
        for (int i = 0; i < T.length; i++) {
            r25 r25Var = (r25) this.e[i].get(str);
            if (r25Var != null) {
                return r25Var;
            }
        }
        return null;
    }

    public final void g(u25 u25Var) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                x25.a(mediaMetadataRetriever, new p25(u25Var));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                HashMap[] mapArr = this.e;
                if (strExtractMetadata != null) {
                    mapArr[0].put("ImageWidth", r25.e(Integer.parseInt(strExtractMetadata), this.g));
                }
                if (strExtractMetadata2 != null) {
                    mapArr[0].put("ImageLength", r25.e(Integer.parseInt(strExtractMetadata2), this.g));
                }
                if (strExtractMetadata3 != null) {
                    int i = Integer.parseInt(strExtractMetadata3);
                    mapArr[0].put("Orientation", r25.e(i != 90 ? i != 180 ? i != 270 ? 1 : 8 : 3 : 6, this.g));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i2 = Integer.parseInt(strExtractMetadata4);
                    int i3 = Integer.parseInt(strExtractMetadata5);
                    if (i3 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    u25Var.d(i2);
                    byte[] bArr = new byte[6];
                    if (u25Var.read(bArr) != 6) {
                        throw new IOException("Can't read identifier");
                    }
                    int i4 = i2 + 6;
                    int i5 = i3 - 6;
                    if (!Arrays.equals(bArr, a0)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i5];
                    if (u25Var.read(bArr2) != i5) {
                        throw new IOException("Can't read exif");
                    }
                    this.o = i4;
                    x(0, bArr2);
                }
                mediaMetadataRetriever.release();
            } catch (RuntimeException unused) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
            }
        } catch (Throwable th) {
            mediaMetadataRetriever.release();
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:87:0x0154, code lost:
    
        r23.b = r22.g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0158, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0148 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x00fb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006a A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0141 A[LOOP:0: B:10:0x0023->B:82:0x0141, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(defpackage.q25 r23, int r24, int r25) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 462
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v25.h(q25, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0126 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x00f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f0 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int i(java.io.BufferedInputStream r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 375
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v25.i(java.io.BufferedInputStream):int");
    }

    public final void j(u25 u25Var) throws IOException {
        int i;
        int i2;
        m(u25Var);
        HashMap[] mapArr = this.e;
        r25 r25Var = (r25) mapArr[1].get("MakerNote");
        if (r25Var != null) {
            u25 u25Var2 = new u25(r25Var.d);
            u25Var2.b = this.g;
            byte[] bArr = A;
            byte[] bArr2 = new byte[bArr.length];
            u25Var2.readFully(bArr2);
            u25Var2.d(0L);
            byte[] bArr3 = B;
            byte[] bArr4 = new byte[bArr3.length];
            u25Var2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                u25Var2.d(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                u25Var2.d(12L);
            }
            y(u25Var2, 6);
            r25 r25Var2 = (r25) mapArr[7].get("PreviewImageStart");
            r25 r25Var3 = (r25) mapArr[7].get("PreviewImageLength");
            if (r25Var2 != null && r25Var3 != null) {
                mapArr[5].put("JPEGInterchangeFormat", r25Var2);
                mapArr[5].put("JPEGInterchangeFormatLength", r25Var3);
            }
            r25 r25Var4 = (r25) mapArr[8].get("AspectFrame");
            if (r25Var4 != null) {
                int[] iArr = (int[]) r25Var4.j(this.g);
                if (iArr == null || iArr.length != 4) {
                    Arrays.toString(iArr);
                    return;
                }
                int i3 = iArr[2];
                int i4 = iArr[0];
                if (i3 <= i4 || (i = iArr[3]) <= (i2 = iArr[1])) {
                    return;
                }
                int i5 = (i3 - i4) + 1;
                int i6 = (i - i2) + 1;
                if (i5 < i6) {
                    int i7 = i5 + i6;
                    i6 = i7 - i6;
                    i5 = i7 - i6;
                }
                r25 r25VarE = r25.e(i5, this.g);
                r25 r25VarE2 = r25.e(i6, this.g);
                mapArr[0].put("ImageWidth", r25VarE);
                mapArr[0].put("ImageLength", r25VarE2);
            }
        }
    }

    public final void k(q25 q25Var) throws IOException {
        if (t) {
            Objects.toString(q25Var);
        }
        q25Var.b = ByteOrder.BIG_ENDIAN;
        byte[] bArr = C;
        q25Var.a(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int i = q25Var.readInt();
                byte[] bArr2 = new byte[4];
                if (q25Var.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing PNG chunktype");
                }
                int i2 = length + 8;
                if (i2 == 16 && !Arrays.equals(bArr2, E)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, F)) {
                    return;
                }
                if (Arrays.equals(bArr2, D)) {
                    byte[] bArr3 = new byte[i];
                    if (q25Var.read(bArr3) != i) {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + pfa.b(bArr2));
                    }
                    int i3 = q25Var.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == i3) {
                        this.o = i2;
                        x(0, bArr3);
                        J();
                        G(new q25(bArr3));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i3 + ", calculated CRC value: " + crc32.getValue());
                }
                int i4 = i + 4;
                q25Var.a(i4);
                length = i2 + i4;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    public final void l(q25 q25Var) throws IOException {
        if (t) {
            Objects.toString(q25Var);
        }
        q25Var.a(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        q25Var.read(bArr);
        q25Var.read(bArr2);
        q25Var.read(bArr3);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        int i3 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i2];
        q25Var.a(i - q25Var.c);
        q25Var.read(bArr4);
        h(new q25(bArr4), i, 5);
        q25Var.a(i3 - q25Var.c);
        q25Var.b = ByteOrder.BIG_ENDIAN;
        int i4 = q25Var.readInt();
        for (int i5 = 0; i5 < i4; i5++) {
            int unsignedShort = q25Var.readUnsignedShort();
            int unsignedShort2 = q25Var.readUnsignedShort();
            if (unsignedShort == S.a) {
                short s = q25Var.readShort();
                short s2 = q25Var.readShort();
                r25 r25VarE = r25.e(s, this.g);
                r25 r25VarE2 = r25.e(s2, this.g);
                HashMap[] mapArr = this.e;
                mapArr[0].put("ImageLength", r25VarE);
                mapArr[0].put("ImageWidth", r25VarE2);
                return;
            }
            q25Var.a(unsignedShort2);
        }
    }

    public final void m(u25 u25Var) throws IOException {
        u(u25Var);
        y(u25Var, 0);
        I(u25Var, 0);
        I(u25Var, 5);
        I(u25Var, 4);
        J();
        if (this.d == 8) {
            HashMap[] mapArr = this.e;
            r25 r25Var = (r25) mapArr[1].get("MakerNote");
            if (r25Var != null) {
                u25 u25Var2 = new u25(r25Var.d);
                u25Var2.b = this.g;
                u25Var2.a(6);
                y(u25Var2, 9);
                r25 r25Var2 = (r25) mapArr[9].get("ColorSpace");
                if (r25Var2 != null) {
                    mapArr[1].put("ColorSpace", r25Var2);
                }
            }
        }
    }

    public final void n(u25 u25Var) throws IOException {
        if (t) {
            Objects.toString(u25Var);
        }
        m(u25Var);
        HashMap[] mapArr = this.e;
        r25 r25Var = (r25) mapArr[0].get("JpgFromRaw");
        if (r25Var != null) {
            h(new q25(r25Var.d), (int) r25Var.c, 5);
        }
        r25 r25Var2 = (r25) mapArr[0].get("ISO");
        r25 r25Var3 = (r25) mapArr[1].get("PhotographicSensitivity");
        if (r25Var2 == null || r25Var3 != null) {
            return;
        }
        mapArr[1].put("PhotographicSensitivity", r25Var2);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x009c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0093 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final byte[] o() throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r8.h
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            byte[] r0 = r8.m
            if (r0 == 0) goto Lb
            return r0
        Lb:
            android.content.res.AssetManager$AssetInputStream r0 = r8.c     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L35
            if (r0 == 0) goto L26
            boolean r2 = r0.markSupported()     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1f
            if (r2 == 0) goto L22
            r0.reset()     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1f
        L18:
            r2 = r1
            goto L4d
        L1a:
            r8 = move-exception
            r2 = r1
        L1c:
            r1 = r0
            goto L8e
        L1f:
            r2 = r1
            goto L97
        L22:
            defpackage.pfa.e(r0)
            return r1
        L26:
            java.lang.String r0 = r8.a     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L35
            if (r0 == 0) goto L38
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L35
            java.lang.String r2 = r8.a     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L35
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L35
            goto L18
        L32:
            r8 = move-exception
            r2 = r1
            goto L8e
        L35:
            r0 = r1
            r2 = r0
            goto L97
        L38:
            java.io.FileDescriptor r0 = r8.b     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L35
            java.io.FileDescriptor r0 = defpackage.w25.b(r0)     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L35
            int r2 = android.system.OsConstants.SEEK_SET     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8b
            r3 = 0
            defpackage.w25.c(r0, r3, r2)     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8b
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8b
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8b
            r7 = r2
            r2 = r0
            r0 = r7
        L4d:
            int r3 = r8.k     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L97
            int r4 = r8.o     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L97
            int r3 = r3 + r4
            long r3 = (long) r3     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L97
            long r3 = r0.skip(r3)     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L97
            int r5 = r8.k     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L97
            int r6 = r8.o     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L97
            int r5 = r5 + r6
            long r5 = (long) r5
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            java.lang.String r4 = "Corrupted image"
            if (r3 != 0) goto L82
            int r3 = r8.l     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L97
            byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L97
            int r5 = r0.read(r3)     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L97
            int r6 = r8.l     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L97
            if (r5 != r6) goto L7c
            r8.m = r3     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L97
            defpackage.pfa.e(r0)
            if (r2 == 0) goto L79
            defpackage.w25.a(r2)     // Catch: java.lang.Exception -> L79
        L79:
            return r3
        L7a:
            r8 = move-exception
            goto L1c
        L7c:
            java.io.IOException r8 = new java.io.IOException     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L97
            r8.<init>(r4)     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L97
            throw r8     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L97
        L82:
            java.io.IOException r8 = new java.io.IOException     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L97
            r8.<init>(r4)     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L97
            throw r8     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L97
        L88:
            r8 = move-exception
            r2 = r0
            goto L8e
        L8b:
            r2 = r0
            r0 = r1
            goto L97
        L8e:
            defpackage.pfa.e(r1)
            if (r2 == 0) goto L96
            defpackage.w25.a(r2)     // Catch: java.lang.Exception -> L96
        L96:
            throw r8
        L97:
            defpackage.pfa.e(r0)
            if (r2 == 0) goto L9f
            defpackage.w25.a(r2)     // Catch: java.lang.Exception -> L9f
        L9f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v25.o():byte[]");
    }

    public final void p(q25 q25Var) throws IOException {
        if (t) {
            Objects.toString(q25Var);
        }
        q25Var.b = ByteOrder.LITTLE_ENDIAN;
        q25Var.a(G.length);
        int i = q25Var.readInt() + 8;
        byte[] bArr = H;
        q25Var.a(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                if (q25Var.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing WebP chunktype");
                }
                int i2 = q25Var.readInt();
                int i3 = length + 8;
                if (Arrays.equals(I, bArr2)) {
                    byte[] bArr3 = new byte[i2];
                    if (q25Var.read(bArr3) == i2) {
                        this.o = i3;
                        x(0, bArr3);
                        G(new q25(bArr3));
                        return;
                    } else {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + pfa.b(bArr2));
                    }
                }
                if (i2 % 2 == 1) {
                    i2++;
                }
                length = i3 + i2;
                if (length == i) {
                    return;
                }
                if (length > i) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                q25Var.a(i2);
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    public final void r(q25 q25Var, HashMap map) throws IOException {
        r25 r25Var = (r25) map.get("JPEGInterchangeFormat");
        r25 r25Var2 = (r25) map.get("JPEGInterchangeFormatLength");
        if (r25Var == null || r25Var2 == null) {
            return;
        }
        int iH = r25Var.h(this.g);
        int iH2 = r25Var2.h(this.g);
        if (this.d == 7) {
            iH += this.p;
        }
        if (iH <= 0 || iH2 <= 0) {
            return;
        }
        this.h = true;
        if (this.a == null && this.c == null && this.b == null) {
            byte[] bArr = new byte[iH2];
            q25Var.skip(iH);
            q25Var.read(bArr);
            this.m = bArr;
        }
        this.k = iH;
        this.l = iH2;
    }

    public final boolean s(HashMap map) {
        r25 r25Var = (r25) map.get("ImageLength");
        r25 r25Var2 = (r25) map.get("ImageWidth");
        if (r25Var == null || r25Var2 == null) {
            return false;
        }
        return r25Var.h(this.g) <= 512 && r25Var2.h(this.g) <= 512;
    }

    public final void t(InputStream inputStream) {
        boolean z2 = t;
        for (int i = 0; i < T.length; i++) {
            try {
                this.e[i] = new HashMap();
            } catch (IOException | UnsupportedOperationException unused) {
                a();
                if (!z2) {
                    return;
                }
            } catch (Throwable th) {
                a();
                if (z2) {
                    v();
                }
                throw th;
            }
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
        int i2 = i(bufferedInputStream);
        this.d = i2;
        if (i2 == 4 || i2 == 9 || i2 == 13 || i2 == 14) {
            q25 q25Var = new q25(bufferedInputStream);
            int i3 = this.d;
            if (i3 == 4) {
                h(q25Var, 0, 0);
            } else if (i3 == 13) {
                k(q25Var);
            } else if (i3 == 9) {
                l(q25Var);
            } else if (i3 == 14) {
                p(q25Var);
            }
        } else {
            u25 u25Var = new u25(bufferedInputStream);
            int i4 = this.d;
            if (i4 == 12) {
                g(u25Var);
            } else if (i4 == 7) {
                j(u25Var);
            } else if (i4 == 10) {
                n(u25Var);
            } else {
                m(u25Var);
            }
            u25Var.d(this.o);
            G(u25Var);
        }
        a();
        if (!z2) {
            return;
        }
        v();
    }

    public final void u(q25 q25Var) throws IOException {
        ByteOrder byteOrderW = w(q25Var);
        this.g = byteOrderW;
        q25Var.b = byteOrderW;
        int unsignedShort = q25Var.readUnsignedShort();
        int i = this.d;
        if (i != 7 && i != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i2 = q25Var.readInt();
        if (i2 < 8) {
            throw new IOException(wn6.h(i2, "Invalid first Ifd offset: "));
        }
        int i3 = i2 - 8;
        if (i3 > 0) {
            q25Var.a(i3);
        }
    }

    public final void v() {
        int i = 0;
        while (true) {
            HashMap[] mapArr = this.e;
            if (i >= mapArr.length) {
                return;
            }
            mapArr[i].size();
            for (Map.Entry entry : mapArr[i].entrySet()) {
                r25 r25Var = (r25) entry.getValue();
                r25Var.toString();
                r25Var.i(this.g);
            }
            i++;
        }
    }

    public final void x(int i, byte[] bArr) throws IOException {
        u25 u25Var = new u25(bArr);
        u(u25Var);
        y(u25Var, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0187  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void y(defpackage.u25 r27, int r28) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 633
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v25.y(u25, int):void");
    }

    public final void z(String str) {
        for (int i = 0; i < T.length; i++) {
            this.e[i].remove(str);
        }
    }

    public v25(FileDescriptor fileDescriptor) throws Throwable {
        boolean z2;
        FileInputStream fileInputStream;
        s25[][] s25VarArr = T;
        this.e = new HashMap[s25VarArr.length];
        this.f = new HashSet(s25VarArr.length);
        this.g = ByteOrder.BIG_ENDIAN;
        if (fileDescriptor != null) {
            FileInputStream fileInputStream2 = null;
            this.c = null;
            this.a = null;
            try {
                w25.c(fileDescriptor, 0L, OsConstants.SEEK_CUR);
                this.b = fileDescriptor;
            } catch (Exception unused) {
                this.b = null;
                z2 = false;
            }
            try {
                fileDescriptor = w25.b(fileDescriptor);
                z2 = true;
                try {
                    fileInputStream = new FileInputStream(fileDescriptor);
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    t(fileInputStream);
                    pfa.e(fileInputStream);
                    if (z2) {
                        try {
                            w25.a(fileDescriptor);
                            return;
                        } catch (Exception unused2) {
                            return;
                        }
                    }
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream2 = fileInputStream;
                    pfa.e(fileInputStream2);
                    if (z2) {
                        try {
                            w25.a(fileDescriptor);
                        } catch (Exception unused3) {
                        }
                    }
                    throw th;
                }
            } catch (Exception e) {
                throw new IOException("Failed to duplicate file descriptor", e);
            }
        }
        throw new NullPointerException("fileDescriptor cannot be null");
    }

    public v25(InputStream inputStream) throws IOException {
        s25[][] s25VarArr = T;
        this.e = new HashMap[s25VarArr.length];
        this.f = new HashSet(s25VarArr.length);
        this.g = ByteOrder.BIG_ENDIAN;
        this.a = null;
        if (inputStream instanceof AssetManager.AssetInputStream) {
            this.c = (AssetManager.AssetInputStream) inputStream;
            this.b = null;
        } else if (inputStream instanceof FileInputStream) {
            FileInputStream fileInputStream = (FileInputStream) inputStream;
            try {
                w25.c(fileInputStream.getFD(), 0L, OsConstants.SEEK_CUR);
                this.c = null;
                this.b = fileInputStream.getFD();
            } catch (Exception unused) {
            }
        } else {
            this.c = null;
            this.b = null;
        }
        t(inputStream);
    }
}
