package defpackage;

import android.media.MediaMuxer;
import android.net.Uri;
import java.io.File;

/* loaded from: classes.dex */
public final /* synthetic */ class t5c {
    public final /* synthetic */ re5 a;

    public /* synthetic */ t5c(re5 re5Var) {
        this.a = re5Var;
    }

    public final MediaMuxer a(int i, jv1 jv1Var) {
        Uri uri = Uri.EMPTY;
        re5 re5Var = this.a;
        if (!(re5Var instanceof re5)) {
            throw new AssertionError("Invalid output options type: ".concat(re5Var.getClass().getSimpleName()));
        }
        File file = re5Var.b.c;
        File parentFile = file.getParentFile();
        if (!(parentFile == null ? false : parentFile.exists() ? parentFile.isDirectory() : parentFile.mkdirs())) {
            file.getAbsolutePath();
        }
        MediaMuxer mediaMuxer = new MediaMuxer(file.getAbsolutePath(), i);
        ((y5c) jv1Var.b).J = Uri.fromFile(file);
        return mediaMuxer;
    }
}
