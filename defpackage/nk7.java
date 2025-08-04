package defpackage;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class nk7 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ok7 Y;
    public final /* synthetic */ v2f Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nk7(ok7 ok7Var, v2f v2fVar, Continuation continuation) {
        super(2, continuation);
        this.Y = ok7Var;
        this.Z = v2fVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((nk7) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        nk7 nk7Var = new nk7(this.Y, this.Z, continuation);
        nk7Var.X = obj;
        return nk7Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws IllegalArgumentException {
        wx3.H(obj);
        ou3 ou3Var = (ou3) this.X;
        for (Bitmap bitmap : (List) this.Y.d.getValue()) {
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
        ((MediaMetadataRetriever) this.Y.f.getValue()).setDataSource(this.Z.l().getPath());
        try {
            String strExtractMetadata = ((MediaMetadataRetriever) this.Y.f.getValue()).extractMetadata(9);
            this.Y.h = strExtractMetadata != null ? Long.parseLong(strExtractMetadata) : this.Z.c();
        } catch (Exception e) {
            udd.s(this.Y.b, "Can't extract duration", e);
            this.Y.h = this.Z.c();
        }
        ArrayList arrayList = new ArrayList();
        int i = this.Y.g;
        int i2 = 0;
        while (true) {
            jue jueVar = jue.a;
            if (i2 >= i || !n1g.A(ou3Var)) {
                return jueVar;
            }
            long j = this.Y.h;
            ok7 ok7Var = this.Y;
            long j2 = (j / ok7Var.g) * i2 * 1000;
            MediaMetadataRetriever mediaMetadataRetriever = (MediaMetadataRetriever) ok7Var.f.getValue();
            uy5 uy5Var = ok7Var.a;
            Bitmap scaledFrameAtTime = mediaMetadataRetriever.getScaledFrameAtTime(j2, 2, uy5Var.b, uy5Var.c);
            if (scaledFrameAtTime != null && n1g.A(ou3Var)) {
                arrayList.add(scaledFrameAtTime);
                this.Y.d.m(null, arrayList);
            }
            i2++;
        }
    }
}
