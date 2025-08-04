package defpackage;

import one.me.profileedit.screens.adminpermissions.ProfileEditAdminPermissionsWidget;

/* loaded from: classes2.dex */
public final class s7b implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ProfileEditAdminPermissionsWidget b;

    public /* synthetic */ s7b(ProfileEditAdminPermissionsWidget profileEditAdminPermissionsWidget, int i) {
        this.a = i;
        this.b = profileEditAdminPermissionsWidget;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        jue jueVar = jue.a;
        ProfileEditAdminPermissionsWidget profileEditAdminPermissionsWidget = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = ProfileEditAdminPermissionsWidget.B0;
                profileEditAdminPermissionsWidget.n0().x();
                break;
            default:
                k77[] k77VarArr2 = ProfileEditAdminPermissionsWidget.B0;
                profileEditAdminPermissionsWidget.n0().r();
                break;
        }
        return jueVar;
    }
}
