package defpackage;

import android.view.View;
import one.me.profileedit.ProfileEditScreen;

/* loaded from: classes2.dex */
public final /* synthetic */ class m9b implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ ProfileEditScreen b;

    public /* synthetic */ m9b(ProfileEditScreen profileEditScreen, int i) {
        this.a = i;
        this.b = profileEditScreen;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ProfileEditScreen profileEditScreen = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = ProfileEditScreen.C0;
                bs4 bs4Var = profileEditScreen.m0().b;
                if (bs4Var.d()) {
                    bs4Var.k();
                    break;
                }
                break;
            default:
                k77[] k77VarArr2 = ProfileEditScreen.C0;
                profileEditScreen.m0().u();
                break;
        }
    }
}
