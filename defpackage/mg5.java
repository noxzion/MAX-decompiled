package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import androidx.core.content.FileProvider;
import java.io.File;
import java.util.UUID;

/* loaded from: classes2.dex */
public final class mg5 implements bf5 {
    public final wu4 b;
    public final Context c;

    public mg5(Context context) {
        this.c = context;
        wu4 wu4Var = new wu4();
        wu4Var.a = "ru.oneme.app.provider";
        this.b = wu4Var;
    }

    public static File g(String str, String str2) {
        File file = new File(str, str2);
        file.mkdirs();
        return file;
    }

    public static Uri r(String str) {
        if (r1g.p(str)) {
            return null;
        }
        return Uri.parse(str);
    }

    public final String b() {
        File externalCacheDir;
        if (Build.VERSION.SDK_INT <= 29 || (externalCacheDir = this.c.getExternalCacheDir()) == null) {
            return c();
        }
        File file = new File(externalCacheDir.getAbsolutePath());
        if (!file.exists() && !file.mkdirs()) {
            udd.T("mg5", "getAppBasePath: mkdirs fails!", new Object[0]);
        }
        return file.getAbsolutePath();
    }

    public final String c() {
        File file = new File(this.c.getCacheDir().getAbsolutePath());
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    public final File d(long j) {
        return new File(g(b(), "audioCache"), us8.j(j, "audio_", ".wav"));
    }

    public final File e(long j) {
        return new File(g(b(), "botCommands"), us8.i(j, "botCommands"));
    }

    public final Uri f(Context context, File file) {
        return FileProvider.d(context, file, this.b.a);
    }

    public final File h(o10 o10Var) {
        File file;
        boolean zP = r1g.p(o10Var.r);
        long j = o10Var.v;
        v00 v00Var = o10Var.j;
        if (!zP) {
            File file2 = new File(o10Var.r);
            if (file2.exists() && file2.length() == v00Var.b && file2.lastModified() == j) {
                return file2;
            }
        }
        long j2 = v00Var.a;
        String strE = js.e(v00Var.c);
        String strE2 = js.e(strE);
        File fileJ = j();
        int iLastIndexOf = strE2.lastIndexOf(46);
        if (iLastIndexOf != -1) {
            file = new File(fileJ, strE2.substring(0, iLastIndexOf) + "_" + j2 + strE2.substring(iLastIndexOf));
        } else {
            file = new File(fileJ, strE2 + "_" + j2);
        }
        if (file.exists()) {
            return file;
        }
        File file3 = new File(j(), strE);
        return (file3.exists() && file3.length() == v00Var.b && file3.lastModified() == j) ? file3 : lp.r(j(), js.e(strE));
    }

    public final File i(String str) {
        return new File(j(), js.e(str));
    }

    public final File j() {
        String str = Environment.DIRECTORY_DOWNLOADS;
        File externalFilesDir = Build.VERSION.SDK_INT == 29 ? this.c.getExternalFilesDir(str) : Environment.getExternalStoragePublicDirectory(str);
        if (externalFilesDir == null) {
            return null;
        }
        File file = new File(externalFilesDir.getAbsolutePath(), "MAX");
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    public final File k(long j) {
        return new File(g(b(), "gifCache"), us8.i(j, "gif_"));
    }

    public final File l(String str) {
        return new File(m(), rf0.h("gif_preview", str));
    }

    public final File m() {
        return g(b(), "imageCache");
    }

    public final File n(String str) {
        return q(str + ".mp4");
    }

    public final File o(String str, String str2) {
        String strH = !r1g.p(str2) ? rf0.h(".", str2) : "";
        if (str == null) {
            str = UUID.randomUUID().toString();
        }
        return q(str + strH);
    }

    public final File p() {
        File file = new File(b(), "showcase");
        if (file.exists() && file.isDirectory()) {
            file.delete();
        }
        return file;
    }

    public final File q(String str) {
        return new File(g(b(), "upload"), js.e(str));
    }

    public final File s(long j) {
        return new File(j(), us8.j(j, "video_", ".mp4"));
    }
}
