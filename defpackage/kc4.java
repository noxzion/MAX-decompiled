package defpackage;

import androidx.media3.common.VideoFrameProcessingException;

/* loaded from: classes.dex */
public final /* synthetic */ class kc4 implements l96, h4f {
    public final /* synthetic */ int a;
    public final /* synthetic */ l4f b;

    public /* synthetic */ kc4(l4f l4fVar, int i) {
        this.a = i;
        this.b = l4fVar;
    }

    @Override // defpackage.l96, defpackage.h4f
    public final void c(VideoFrameProcessingException videoFrameProcessingException) {
        int i = this.a;
        this.b.c(videoFrameProcessingException);
    }
}
