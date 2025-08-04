package defpackage;

import android.net.Uri;
import java.io.File;

/* loaded from: classes2.dex */
public final class mz extends tk7 {
    public static final /* synthetic */ int D0 = 0;
    public final long A0;
    public File B0;
    public final Uri C0;
    public o10 y0;
    public final long z0;

    /* JADX WARN: Illegal instructions before constructor call */
    public mz(o10 o10Var, a10 a10Var, long j, long j2, Uri uri) {
        String strA;
        String str;
        long jHashCode = o10Var.q.hashCode();
        String str2 = o10Var.r;
        String strA2 = (str2 == null || str2.length() == 0) ? a10Var.a() : at7.y(str2);
        boolean z = a10Var.X;
        String str3 = a10Var.z0;
        if (z) {
            if (str3 == null) {
                strA = a10Var.a();
                str = strA;
            }
            str = str3;
        } else {
            if (str2 == null || str2.length() == 0) {
                if (str3 == null) {
                    strA = a10Var.a();
                }
                str = str3;
            } else {
                strA = at7.y(str2);
            }
            str = strA;
        }
        super(1, jHashCode, strA2, str, 0, 0L, a10Var.X ? "image/gif" : "image/jpeg", 0L, null);
        this.y0 = o10Var;
        this.z0 = j;
        this.A0 = j2;
        this.C0 = uri;
    }

    @Override // defpackage.tk7, defpackage.o2
    public final String a() {
        Uri uri = this.C0;
        if (uri != null) {
            return String.valueOf(uri);
        }
        File file = this.B0;
        if (file == null) {
            return super.a();
        }
        String path = file.getPath();
        if (path != null) {
            return path;
        }
        Uri uriC = c();
        if (uriC != null) {
            return uriC.getPath();
        }
        return null;
    }

    @Override // defpackage.tk7
    public final Uri c() {
        Uri uri = this.C0;
        if (uri != null) {
            return uri;
        }
        Uri uriX = at7.x(this.y0.r);
        return uriX != null ? uriX : super.c();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public mz(o10 o10Var, n10 n10Var, int i, long j, long j2, Uri uri, boolean z) {
        String string;
        int i2 = (z && i == 2) ? 11 : 3;
        long jHashCode = o10Var.q.hashCode();
        String str = o10Var.r;
        if (str != null && str.length() != 0) {
            string = Uri.fromFile(new File(str)).toString();
        } else {
            string = n10Var.h;
        }
        super(i2, jHashCode, string, n10Var.d, 0, n10Var.c, "video/mp4", 0L, null);
        this.y0 = o10Var;
        this.z0 = j;
        this.A0 = j2;
        this.C0 = uri;
    }
}
