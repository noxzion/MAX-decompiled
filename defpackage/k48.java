package defpackage;

import androidx.media3.common.PlaybackException;

/* loaded from: classes.dex */
public final /* synthetic */ class k48 implements lh7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ PlaybackException b;

    public /* synthetic */ k48(int i, PlaybackException playbackException) {
        this.a = i;
        this.b = playbackException;
    }

    @Override // defpackage.lh7
    public final void invoke(Object obj) {
        hya hyaVar = (hya) obj;
        switch (this.a) {
            case 0:
                hyaVar.r0(this.b);
                break;
            case 1:
                hyaVar.x0(this.b);
                break;
            case 2:
                hyaVar.r0(this.b);
                break;
            default:
                hyaVar.x0(this.b);
                break;
        }
    }
}
