package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class kc5 {
    public static final /* synthetic */ pz4 X;
    public static final j06 b;
    public static final kc5 c;
    public static final /* synthetic */ kc5[] o;
    public final ec5 a;

    static {
        kc5 kc5Var = new kc5("UNKNOWN", 0, ec5.X);
        c = kc5Var;
        ec5 ec5Var = ec5.Y;
        kc5 kc5Var2 = new kc5("PDF", 1, ec5Var);
        kc5 kc5Var3 = new kc5("PPT", 2, ec5Var);
        kc5 kc5Var4 = new kc5("PPTX", 3, ec5Var);
        kc5 kc5Var5 = new kc5("KEY", 4, ec5Var);
        ec5 ec5Var2 = ec5.Z;
        kc5 kc5Var6 = new kc5("XLS", 5, ec5Var2);
        kc5 kc5Var7 = new kc5("XLSX", 6, ec5Var2);
        kc5 kc5Var8 = new kc5("CSV", 7, ec5Var2);
        ec5 ec5Var3 = ec5.w0;
        kc5 kc5Var9 = new kc5("DOC", 8, ec5Var3);
        kc5 kc5Var10 = new kc5("DOCX", 9, ec5Var3);
        kc5 kc5Var11 = new kc5("TXT", 10, ec5Var3);
        kc5 kc5Var12 = new kc5("RTF", 11, ec5Var3);
        ec5 ec5Var4 = ec5.x0;
        kc5 kc5Var13 = new kc5("JPG", 12, ec5Var4);
        kc5 kc5Var14 = new kc5("PNG", 13, ec5Var4);
        kc5 kc5Var15 = new kc5("GIF", 14, ec5Var4);
        kc5 kc5Var16 = new kc5("BMP", 15, ec5Var4);
        kc5 kc5Var17 = new kc5("HEIC", 16, ec5Var4);
        kc5 kc5Var18 = new kc5("WEBP", 17, ec5Var4);
        ec5 ec5Var5 = ec5.y0;
        kc5 kc5Var19 = new kc5("MP4", 18, ec5Var5);
        kc5 kc5Var20 = new kc5("MOV", 19, ec5Var5);
        kc5 kc5Var21 = new kc5("AVI", 20, ec5Var5);
        kc5 kc5Var22 = new kc5("MKV", 21, ec5Var5);
        kc5 kc5Var23 = new kc5("WEBM", 22, ec5Var5);
        ec5 ec5Var6 = ec5.z0;
        kc5 kc5Var24 = new kc5("ZIP", 23, ec5Var6);
        kc5 kc5Var25 = new kc5("RAR", 24, ec5Var6);
        kc5 kc5Var26 = new kc5("Z7", 25, ec5Var6);
        kc5 kc5Var27 = new kc5("TAR", 26, ec5Var6);
        kc5 kc5Var28 = new kc5("GZ", 27, ec5Var6);
        ec5 ec5Var7 = ec5.A0;
        kc5 kc5Var29 = new kc5("EXE", 28, ec5Var7);
        kc5 kc5Var30 = new kc5("APK", 29, ec5Var7);
        kc5 kc5Var31 = new kc5("DMG", 30, ec5Var7);
        kc5 kc5Var32 = new kc5("BAT", 31, ec5Var7);
        kc5 kc5Var33 = new kc5("SH", 32, ec5Var7);
        ec5 ec5Var8 = ec5.B0;
        kc5[] kc5VarArr = {kc5Var, kc5Var2, kc5Var3, kc5Var4, kc5Var5, kc5Var6, kc5Var7, kc5Var8, kc5Var9, kc5Var10, kc5Var11, kc5Var12, kc5Var13, kc5Var14, kc5Var15, kc5Var16, kc5Var17, kc5Var18, kc5Var19, kc5Var20, kc5Var21, kc5Var22, kc5Var23, kc5Var24, kc5Var25, kc5Var26, kc5Var27, kc5Var28, kc5Var29, kc5Var30, kc5Var31, kc5Var32, kc5Var33, new kc5("MP3", 33, ec5Var8), new kc5("WAV", 34, ec5Var8), new kc5("AAC", 35, ec5Var8), new kc5("OGG", 36, ec5Var8), new kc5("FLAC", 37, ec5Var8)};
        o = kc5VarArr;
        X = new pz4(kc5VarArr);
        b = new j06();
    }

    public kc5(String str, int i, ec5 ec5Var) {
        this.a = ec5Var;
    }

    public static kc5 valueOf(String str) {
        return (kc5) Enum.valueOf(kc5.class, str);
    }

    public static kc5[] values() {
        return (kc5[]) o.clone();
    }
}
