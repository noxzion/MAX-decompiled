package defpackage;

import androidx.media3.common.VideoFrameProcessingException;

/* loaded from: classes.dex */
public final /* synthetic */ class lc4 implements i4f {
    public final /* synthetic */ int a;
    public final /* synthetic */ rc4 b;
    public final /* synthetic */ jn c;

    public /* synthetic */ lc4(rc4 rc4Var, jn jnVar, int i) {
        this.a = i;
        this.b = rc4Var;
        this.c = jnVar;
    }

    @Override // defpackage.i4f
    public final void run() throws VideoFrameProcessingException {
        switch (this.a) {
            case 0:
                this.b.a(this.c, true);
                break;
            default:
                this.b.a(this.c, false);
                break;
        }
    }
}
