package defpackage;

import android.media.AudioTrack;

/* loaded from: classes.dex */
public final class z44 extends AudioTrack.StreamEventCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z44(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.media.AudioTrack.StreamEventCallback
    public final void onDataRequest(AudioTrack audioTrack, int i) {
        o45 o45Var;
        c54 c54Var;
        lhd lhdVar;
        p45 p45Var;
        switch (this.a) {
            case 0:
                ul7 ul7Var = (ul7) this.b;
                swb.h(audioTrack == ((b54) ul7Var.c).u);
                b54 b54Var = (b54) ul7Var.c;
                wwc wwcVar = b54Var.r;
                if (wwcVar != null && b54Var.U && (o45Var = ((l28) wwcVar.b).e2) != null) {
                    o45Var.a.w0.c(2);
                    break;
                }
                break;
            default:
                a54 a54Var = (a54) this.b;
                if (audioTrack.equals(a54Var.c.w) && (lhdVar = (c54Var = a54Var.c).s) != null && c54Var.Y && (p45Var = ((m28) lhdVar.b).V0) != null) {
                    p45Var.a();
                    break;
                }
                break;
        }
    }

    @Override // android.media.AudioTrack.StreamEventCallback
    public void onPresentationEnded(AudioTrack audioTrack) {
        switch (this.a) {
            case 1:
                a54 a54Var = (a54) this.b;
                if (audioTrack.equals(a54Var.c.w)) {
                    a54Var.c.X = true;
                    break;
                }
                break;
            default:
                super.onPresentationEnded(audioTrack);
                break;
        }
    }

    @Override // android.media.AudioTrack.StreamEventCallback
    public final void onTearDown(AudioTrack audioTrack) {
        o45 o45Var;
        c54 c54Var;
        lhd lhdVar;
        p45 p45Var;
        switch (this.a) {
            case 0:
                ul7 ul7Var = (ul7) this.b;
                swb.h(audioTrack == ((b54) ul7Var.c).u);
                b54 b54Var = (b54) ul7Var.c;
                wwc wwcVar = b54Var.r;
                if (wwcVar != null && b54Var.U && (o45Var = ((l28) wwcVar.b).e2) != null) {
                    o45Var.a.w0.c(2);
                    break;
                }
                break;
            default:
                a54 a54Var = (a54) this.b;
                if (audioTrack.equals(a54Var.c.w) && (lhdVar = (c54Var = a54Var.c).s) != null && c54Var.Y && (p45Var = ((m28) lhdVar.b).V0) != null) {
                    p45Var.a();
                    break;
                }
                break;
        }
    }
}
