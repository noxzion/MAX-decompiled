package defpackage;

import android.net.Uri;
import android.text.format.DateFormat;
import one.me.sdk.media.transformer.MediaTransformException;

/* loaded from: classes2.dex */
public final class cg8 extends eg8 {
    public final MediaTransformException e;

    public cg8(long j, long j2, yf8 yf8Var, Object obj, MediaTransformException mediaTransformException) {
        super(j, j2, yf8Var, obj);
        this.e = mediaTransformException;
    }

    public final String toString() {
        String string;
        xu5[] xu5VarArr;
        xu5[] xu5VarArr2;
        xu5[] xu5VarArr3;
        k58 k58Var = (k58) ((fg8) this.d).b.get();
        float f = (r1.a - this.a) / 1000.0f;
        if (k58Var == null || (string = Boolean.valueOf(k58Var.b).toString()) == null) {
            string = "?";
        }
        Object objValueOf = null;
        if (k58Var != null) {
            if ((k58Var.a != -9223372036854775807L ? k58Var : null) != null) {
                objValueOf = Float.valueOf(r8.a / 1000000.0f);
            }
        }
        Object objValueOf2 = (k58Var == null || (xu5VarArr3 = k58Var.c) == null) ? "?" : Integer.valueOf(xu5VarArr3.length);
        Object objValueOf3 = (k58Var == null || (xu5VarArr2 = k58Var.d) == null) ? "?" : Integer.valueOf(xu5VarArr2.length);
        Object objValueOf4 = (k58Var == null || (xu5VarArr = k58Var.e) == null) ? "?" : Integer.valueOf(xu5VarArr.length);
        yf8 yf8Var = this.c;
        Uri uri = yf8Var.b;
        Object obj = objValueOf != null ? objValueOf : "?";
        String str = yf8Var.c;
        boolean z = yf8Var.j;
        boolean z2 = yf8Var.k;
        boolean z3 = yf8Var.i;
        int i = yf8Var.d;
        int i2 = yf8Var.e;
        float f2 = yf8Var.f / 1000000.0f;
        float f3 = yf8Var.g;
        float f4 = yf8Var.h;
        long j = this.a;
        long j2 = this.b;
        String str2 = "[" + ((Object) DateFormat.format("yyyy-MM-dd kk:mm:ss", j)) + ", " + ((Object) DateFormat.format("yyyy-MM-dd kk:mm:ss", j2)) + "]";
        return i0e.D("\n            MediaTransformResult.Failure(\n              in={\n                  uri=" + uri + "\n                  MediaInfo(\n                      took=" + f + " s\n                      duration=" + obj + " s\n                      hdr=" + string + "\n                      video_tracks=" + objValueOf2 + "\n                      audio_tracks=" + objValueOf3 + "\n                      other_tracks=" + objValueOf4 + "\n                  )\n              }\n              out=" + str + "\n              request={\n                  settings={\n                      hdr_allowed=" + z + "\n                      hevc_allowed=" + z2 + "\n                      ping_delay=500 ms\n                      stuck_delay=300000 ms\n                  }\n                  mute=" + z3 + "\n                  video_size=" + i + "x" + i2 + "\n                  video_bitrate=" + f2 + " Mbps\n                  position_range=[" + f3 + ", " + f4 + "]\n              }\n              took=" + ((Object) str2) + ", " + ((this.b - this.a) / 1000.0f) + " s\n              error=" + this.e + "\n            )\n        ");
    }
}
