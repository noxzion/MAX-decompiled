package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;
import one.me.chats.search.ChatsListSearchScreen;
import one.me.sdk.lists.widgets.EmptyRecyclerView;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;
import ru.ok.tamtam.stickers.view.RecyclerAutofitGridView;

/* loaded from: classes2.dex */
public final class jw4 extends h6c {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ jw4(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.h6c
    public void a() {
        switch (this.a) {
            case 0:
                ((EmptyRecyclerView) this.b).F0();
                break;
            case 2:
                ((mu7) this.b).b(true);
                break;
            case 3:
                ((jc6) this.b).a();
                break;
            case 4:
                zg9 zg9Var = (zg9) this.b;
                zg9Var.e = zg9Var.c.j();
                u93 u93Var = zg9Var.d;
                ((t93) u93Var.e).m();
                u93Var.c();
                break;
            case 5:
                ((RecyclerAutofitGridView) this.b).F0();
                break;
            case 6:
                RecyclerView recyclerView = (RecyclerView) this.b;
                recyclerView.n(null);
                recyclerView.w1.g = true;
                recyclerView.k0(true);
                if (!recyclerView.w0.D()) {
                    recyclerView.requestLayout();
                    break;
                }
                break;
            case 8:
                ((ur3) this.b).s();
                break;
        }
    }

    @Override // defpackage.h6c
    public void b(int i, int i2) {
        switch (this.a) {
            case 2:
                a();
                break;
            case 3:
                ((jc6) this.b).a();
                break;
            case 4:
                zg9 zg9Var = (zg9) this.b;
                u93 u93Var = zg9Var.d;
                ((t93) u93Var.e).o(i + u93Var.d(zg9Var), i2, null);
                break;
            case 7:
                ((s16) this.b).invoke();
                break;
            case 8:
                ((ur3) this.b).s();
                break;
        }
    }

    @Override // defpackage.h6c
    public void c(int i, int i2, Object obj) {
        switch (this.a) {
            case 2:
                a();
                break;
            case 3:
                ((jc6) this.b).a();
                break;
            case 4:
                zg9 zg9Var = (zg9) this.b;
                u93 u93Var = zg9Var.d;
                ((t93) u93Var.e).o(i + u93Var.d(zg9Var), i2, obj);
                break;
            case 5:
            default:
                super.c(i, i2, obj);
                break;
            case 6:
                RecyclerView recyclerView = (RecyclerView) this.b;
                recyclerView.n(null);
                b9 b9Var = recyclerView.w0;
                if (i2 >= 1) {
                    ArrayList arrayList = (ArrayList) b9Var.o;
                    arrayList.add(b9Var.H(obj, 4, i, i2));
                    b9Var.b |= 4;
                    if (arrayList.size() == 1) {
                        h();
                        break;
                    }
                } else {
                    b9Var.getClass();
                    break;
                }
                break;
            case 7:
                ((s16) this.b).invoke();
                break;
            case 8:
                ((ur3) this.b).s();
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b5  */
    @Override // defpackage.h6c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(int r6, int r7) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jw4.d(int, int):void");
    }

    @Override // defpackage.h6c
    public void e(int i, int i2) {
        switch (this.a) {
            case 2:
                a();
                break;
            case 3:
                ((jc6) this.b).a();
                break;
            case 4:
                zg9 zg9Var = (zg9) this.b;
                u93 u93Var = zg9Var.d;
                int iD = u93Var.d(zg9Var);
                ((t93) u93Var.e).n(i + iD, i2 + iD);
                break;
            case 6:
                RecyclerView recyclerView = (RecyclerView) this.b;
                recyclerView.n(null);
                b9 b9Var = recyclerView.w0;
                b9Var.getClass();
                if (i != i2) {
                    ArrayList arrayList = (ArrayList) b9Var.o;
                    arrayList.add(b9Var.H(null, 8, i, i2));
                    b9Var.b |= 8;
                    if (arrayList.size() == 1) {
                        h();
                        break;
                    }
                }
                break;
            case 7:
                ((s16) this.b).invoke();
                break;
            case 8:
                ((ur3) this.b).s();
                break;
        }
    }

    @Override // defpackage.h6c
    public void f(int i, int i2) {
        Object obj = this.b;
        switch (this.a) {
            case 0:
                ((EmptyRecyclerView) obj).F0();
                break;
            case 1:
                k77[] k77VarArr = ChatsListSearchScreen.N0;
                ChatsListSearchScreen chatsListSearchScreen = (ChatsListSearchScreen) obj;
                if (((js2) chatsListSearchScreen.m0().J0.a.getValue()).d.isEmpty()) {
                    ((EndlessRecyclerView2) chatsListSearchScreen.K0.T0(chatsListSearchScreen, ChatsListSearchScreen.N0[3])).setRefreshingNext(false);
                    break;
                }
                break;
            case 2:
                a();
                break;
            case 3:
                ((jc6) obj).a();
                break;
            case 4:
                zg9 zg9Var = (zg9) obj;
                zg9Var.e -= i2;
                u93 u93Var = zg9Var.d;
                ((t93) u93Var.e).a.f(i + u93Var.d(zg9Var), i2);
                if (zg9Var.e < 1 && zg9Var.c.c == 2) {
                    u93Var.c();
                    break;
                }
                break;
            case 6:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.n(null);
                b9 b9Var = recyclerView.w0;
                if (i2 >= 1) {
                    ArrayList arrayList = (ArrayList) b9Var.o;
                    arrayList.add(b9Var.H(null, 2, i, i2));
                    b9Var.b |= 2;
                    if (arrayList.size() == 1) {
                        h();
                        break;
                    }
                } else {
                    b9Var.getClass();
                    break;
                }
                break;
            case 7:
                ((s16) obj).invoke();
                break;
            case 8:
                ((ur3) obj).s();
                break;
        }
    }

    @Override // defpackage.h6c
    public void g() {
        f6c f6cVar;
        switch (this.a) {
            case 4:
                ((zg9) this.b).d.c();
                break;
            case 6:
                RecyclerView recyclerView = (RecyclerView) this.b;
                if (recyclerView.o != null && (f6cVar = recyclerView.E0) != null) {
                    int iT = hr1.t(f6cVar.c);
                    if (iT != 1) {
                        if (iT == 2) {
                        }
                    } else if (f6cVar.j() <= 0) {
                    }
                    recyclerView.requestLayout();
                    break;
                }
                break;
        }
    }

    public void h() {
        boolean z = RecyclerView.U1;
        RecyclerView recyclerView = (RecyclerView) this.b;
        if (z && recyclerView.L0 && recyclerView.K0) {
            WeakHashMap weakHashMap = eaf.a;
            recyclerView.postOnAnimation(recyclerView.A0);
        } else {
            recyclerView.S0 = true;
            recyclerView.requestLayout();
        }
    }
}
