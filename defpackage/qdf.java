package defpackage;

import android.media.VolumeProvider;

/* loaded from: classes.dex */
public final class qdf extends VolumeProvider {
    public final /* synthetic */ oza a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qdf(oza ozaVar, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = ozaVar;
    }

    @Override // android.media.VolumeProvider
    public final void onAdjustVolume(int i) {
        oza ozaVar = this.a;
        ozaVar.getClass();
        oze.W(ozaVar.f, new nza(ozaVar, i, 1, 1));
    }

    @Override // android.media.VolumeProvider
    public final void onSetVolumeTo(int i) {
        oza ozaVar = this.a;
        ozaVar.getClass();
        oze.W(ozaVar.f, new nza(ozaVar, i, 1, 0));
    }
}
