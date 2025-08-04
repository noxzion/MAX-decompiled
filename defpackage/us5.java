package defpackage;

import android.view.View;
import one.me.folders.pickerfolders.FoldersPickerScreen;

/* loaded from: classes.dex */
public final /* synthetic */ class us5 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ FoldersPickerScreen b;

    public /* synthetic */ us5(FoldersPickerScreen foldersPickerScreen, int i) {
        this.a = i;
        this.b = foldersPickerScreen;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        FoldersPickerScreen foldersPickerScreen = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = FoldersPickerScreen.w0;
                ft5 ft5VarL0 = foldersPickerScreen.l0();
                ft5VarL0.getClass();
                xs7.D(ft5VarL0.a, sk9.a.plus(((n3a) ft5VarL0.X).b()), ru3.c, new et5(ft5VarL0, null));
                foldersPickerScreen.getRouter().C();
                break;
            default:
                k77[] k77VarArr2 = FoldersPickerScreen.w0;
                er5 er5Var = er5.c;
                foldersPickerScreen.getClass();
                k77 k77Var = FoldersPickerScreen.w0[0];
                long jLongValue = ((Number) foldersPickerScreen.b.a(foldersPickerScreen)).longValue();
                er5Var.P1().d();
                er5Var.P1().b(":settings/folder/create?chat_id=" + jLongValue, null);
                break;
        }
    }
}
