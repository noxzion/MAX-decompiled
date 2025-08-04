package defpackage;

import ru.ok.messages.settings.caching.FrgCachingSettings;

/* loaded from: classes2.dex */
public final /* synthetic */ class w06 implements of3, ifd {
    public final /* synthetic */ FrgCachingSettings a;

    public String a(float f) {
        return this.a.K1[(int) f];
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        xi4 xi4Var = (xi4) obj;
        FrgCachingSettings frgCachingSettings = this.a;
        if (frgCachingSettings.C1 == null) {
            frgCachingSettings.C1 = new n83();
        }
        frgCachingSettings.C1.a(xi4Var);
    }
}
