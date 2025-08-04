package defpackage;

import one.me.folders.edit.FolderEditScreen;

/* loaded from: classes.dex */
public final /* synthetic */ class yp5 implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ FolderEditScreen b;

    public /* synthetic */ yp5(FolderEditScreen folderEditScreen, int i) {
        this.a = i;
        this.b = folderEditScreen;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        jue jueVar = jue.a;
        FolderEditScreen folderEditScreen = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = FolderEditScreen.w0;
                folderEditScreen.n0();
                ex9 onBackPressedDispatcher = folderEditScreen.getOnBackPressedDispatcher();
                if (onBackPressedDispatcher != null) {
                    onBackPressedDispatcher.d();
                    break;
                }
                break;
            default:
                k77[] k77VarArr2 = FolderEditScreen.w0;
                folderEditScreen.m0().u();
                folderEditScreen.n0();
                break;
        }
        return jueVar;
    }
}
