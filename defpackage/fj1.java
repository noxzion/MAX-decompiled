package defpackage;

import android.media.VolumeProvider;
import one.me.calls.impl.service.CallServiceImpl;

/* loaded from: classes.dex */
public final class fj1 extends VolumeProvider {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fj1(oza ozaVar, int i, int i2, int i3) {
        super(i, i2, i3);
        this.b = ozaVar;
    }

    @Override // android.media.VolumeProvider
    public final void onAdjustVolume(int i) {
        switch (this.a) {
            case 0:
                udd.q("CallServiceTag", "on adjust volume changed: " + i);
                ((a61) ((CallServiceImpl) this.b).Y.getValue()).a();
                break;
            default:
                oza ozaVar = (oza) this.b;
                ozaVar.getClass();
                oze.W(ozaVar.f, new nza(ozaVar, i, 1, 1));
                break;
        }
    }

    @Override // android.media.VolumeProvider
    public void onSetVolumeTo(int i) {
        switch (this.a) {
            case 1:
                oza ozaVar = (oza) this.b;
                ozaVar.getClass();
                oze.W(ozaVar.f, new nza(ozaVar, i, 1, 0));
                break;
            default:
                super.onSetVolumeTo(i);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fj1(CallServiceImpl callServiceImpl) {
        super(1, 0, 0);
        this.b = callServiceImpl;
    }
}
