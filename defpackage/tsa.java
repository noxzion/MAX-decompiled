package defpackage;

import android.content.Context;
import one.me.chats.picker.chats.PickerChatsListWidget2;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;

/* loaded from: classes.dex */
public final /* synthetic */ class tsa implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ PickerChatsListWidget2 b;

    public /* synthetic */ tsa(PickerChatsListWidget2 pickerChatsListWidget2, int i) {
        this.a = i;
        this.b = pickerChatsListWidget2;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        PickerChatsListWidget2 pickerChatsListWidget2 = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = PickerChatsListWidget2.G0;
                tp2 tp2Var = tp2.a;
                qr2 qr2Var = new qr2((Context) tp2Var.getAccessor().c(Context.class), new qga(7), tp2Var.getAccessor().d(f03.class), tp2Var.getAccessor().d(xzc.class), tp2Var.getAccessor().d(jb5.class), tp2Var.getAccessor().d(q2b.class), tp2Var.getAccessor().d(ho2.class), tp2Var.getAccessor().d(go2.class));
                r7e r7eVar = new r7e(new qga(8));
                f03 f03Var = (f03) tp2Var.getAccessor().c(f03.class);
                pae paeVarD = tp2Var.d();
                rw6 rw6Var = new rw6(qr2Var);
                ok3 ok3Var = (ok3) tp2Var.getAccessor().c(ok3.class);
                r7e r7eVarD = tp2Var.getAccessor().d(vs7.class);
                kr2 kr2VarA = ((mq2) tp2Var.getAccessor().c(mq2.class)).a(pickerChatsListWidget2.b);
                k77 k77Var = PickerChatsListWidget2.G0[0];
                return new ksa(pickerChatsListWidget2.b, kr2VarA, ok3Var, f03Var, new tsa(pickerChatsListWidget2, 4), (q72) pickerChatsListWidget2.c.a(pickerChatsListWidget2), paeVarD, r7eVarD, rw6Var, r7eVar);
            case 1:
                k77[] k77VarArr2 = PickerChatsListWidget2.G0;
                p4a p4aVar = new p4a(pickerChatsListWidget2.getContext(), null);
                p4aVar.setIcon(phc.O0);
                p4aVar.setTitle(new hge(rhc.d));
                p4aVar.setSubtitle(new hge(rhc.c));
                return p4aVar;
            case 2:
                k77[] k77VarArr3 = PickerChatsListWidget2.G0;
                EndlessRecyclerView2 endlessRecyclerView2 = new EndlessRecyclerView2(pickerChatsListWidget2.getContext(), null, 6);
                endlessRecyclerView2.setId(f2a.k);
                endlessRecyclerView2.setClipChildren(false);
                endlessRecyclerView2.setClipToPadding(false);
                endlessRecyclerView2.setClipToOutline(false);
                return endlessRecyclerView2;
            case 3:
                k77[] k77VarArr4 = PickerChatsListWidget2.G0;
                return new tw2(new tsa(pickerChatsListWidget2, 5), new e98(16, pickerChatsListWidget2), new usa(pickerChatsListWidget2, 0), new usa(pickerChatsListWidget2, 1));
            case 4:
                k77 k77Var2 = PickerChatsListWidget2.G0[1];
                return Boolean.valueOf(((Boolean) pickerChatsListWidget2.o.a(pickerChatsListWidget2)).booleanValue() && hhd.f(pickerChatsListWidget2.b, "all.chat.folder"));
            default:
                k77[] k77VarArr5 = PickerChatsListWidget2.G0;
                return xy6.n(pickerChatsListWidget2.getContext());
        }
    }
}
