package defpackage;

import one.me.settings.privacy.ui.SettingsPrivacyScreen;

/* loaded from: classes2.dex */
public final /* synthetic */ class d9d implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ SettingsPrivacyScreen b;

    public /* synthetic */ d9d(SettingsPrivacyScreen settingsPrivacyScreen, int i) {
        this.a = i;
        this.b = settingsPrivacyScreen;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        SettingsPrivacyScreen settingsPrivacyScreen = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = SettingsPrivacyScreen.Z;
                y8d y8dVar = y8d.a;
                return new t9d(new m5d(y8dVar.getAccessor().d(tt0.class), (pae) ((r7e) y8dVar.b()).getValue()), new v2b(y8dVar.getAccessor().d(f03.class), 10, new d9d(settingsPrivacyScreen, 1)), (pae) ((r7e) y8dVar.b()).getValue(), y8dVar.getAccessor().d(qpc.class), y8dVar.getAccessor().d(xzc.class), y8dVar.getAccessor().d(f03.class), y8dVar.getAccessor().d(jb5.class), y8dVar.getAccessor().d(pk.class), y8dVar.getAccessor().d(b9e.class), (oa3) y8dVar.getAccessor().c(oa3.class));
            default:
                k77[] k77VarArr2 = SettingsPrivacyScreen.Z;
                return settingsPrivacyScreen.getContext();
        }
    }
}
