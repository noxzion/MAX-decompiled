package defpackage;

import android.util.Size;
import one.me.sdk.gl.effects.VideoMessageStencilHolder;
import one.me.sdk.gl.effects.objects.FrameBuffer;

/* loaded from: classes2.dex */
public final class msd {
    public final Size a;
    public final int b;
    public final int c;
    public final String d;
    public final VideoMessageStencilHolder e;
    public final FrameBuffer f;

    public msd(Size size) {
        this.a = size;
        this.b = size.getWidth();
        this.c = size.getHeight();
        String name = msd.class.getName();
        this.d = name;
        VideoMessageStencilHolder videoMessageStencilHolder = new VideoMessageStencilHolder(size.getWidth(), size.getHeight());
        this.e = videoMessageStencilHolder;
        this.f = new FrameBuffer(size.getWidth(), size.getHeight());
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, name, "init, previewSize=" + size, null);
        }
        videoMessageStencilHolder.notifyRecording(true);
    }
}
