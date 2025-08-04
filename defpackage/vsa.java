package defpackage;

import one.me.chats.picker.chats.PickerChatsListWidget2;

/* loaded from: classes.dex */
public final class vsa implements fra {
    public final /* synthetic */ PickerChatsListWidget2 a;

    public vsa(PickerChatsListWidget2 pickerChatsListWidget2) {
        this.a = pickerChatsListWidget2;
    }

    @Override // defpackage.fra
    public final boolean r(long j, yta ytaVar) {
        k77[] k77VarArr = PickerChatsListWidget2.G0;
        PickerChatsListWidget2 pickerChatsListWidget2 = this.a;
        pickerChatsListWidget2.getClass();
        k77 k77Var = PickerChatsListWidget2.G0[2];
        if (((Boolean) pickerChatsListWidget2.X.a(pickerChatsListWidget2)).booleanValue()) {
            return false;
        }
        u16 u16Var = pickerChatsListWidget2.Y;
        if (u16Var != null) {
            u16Var.invoke(Boolean.TRUE);
        }
        pickerChatsListWidget2.n0().q(j, ytaVar);
        return true;
    }

    @Override // defpackage.fra
    public final void z(long j, yta ytaVar) {
        k77[] k77VarArr = PickerChatsListWidget2.G0;
        this.a.n0().q(j, ytaVar);
    }
}
