package defpackage;

import android.content.res.Resources;
import one.me.chats.picker.PickerChatsListWidget;
import one.me.chats.picker.members.PickerMembersListWidget;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;

/* loaded from: classes2.dex */
public final /* synthetic */ class oy4 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ EndlessRecyclerView2 b;

    public /* synthetic */ oy4(EndlessRecyclerView2 endlessRecyclerView2, int i) {
        this.a = i;
        this.b = endlessRecyclerView2;
    }

    @Override // defpackage.s16
    public final Object invoke() throws Resources.NotFoundException {
        EndlessRecyclerView2 endlessRecyclerView2 = this.b;
        switch (this.a) {
            case 0:
                int i = EndlessRecyclerView2.m2;
                break;
            case 1:
                k77[] k77VarArr = PickerChatsListWidget.A0;
                break;
            default:
                k77[] k77VarArr2 = PickerMembersListWidget.B0;
                break;
        }
        return xy6.n(endlessRecyclerView2.getContext());
    }
}
