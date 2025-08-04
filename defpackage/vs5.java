package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import one.me.chats.picker.contacts.PickerContactsListWidget;
import one.me.folders.pickerfolders.FoldersPickerScreen;

/* loaded from: classes.dex */
public final /* synthetic */ class vs5 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ RecyclerView b;

    public /* synthetic */ vs5(RecyclerView recyclerView, int i) {
        this.a = i;
        this.b = recyclerView;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        RecyclerView recyclerView = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = FoldersPickerScreen.w0;
                break;
            default:
                k77[] k77VarArr2 = PickerContactsListWidget.C0;
                break;
        }
        return xy6.n(recyclerView.getContext());
    }
}
