package defpackage;

import android.view.View;
import one.me.keyboardmedia.stickers.KeyboardStickersWidget;
import one.me.messages.list.ui.MessagesListWidget;
import one.me.stickerspreview.set.StickerSetBottomSheet;
import one.me.stickerssearch.StickersSearchScreen;
import one.me.stickerssettings.stickersscreen.StickersScreen;

/* loaded from: classes2.dex */
public final class i87 implements o6c {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i87(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    private final void a(View view) {
    }

    private final void c(View view) {
    }

    private final void e(View view) {
    }

    private final void f(View view) {
    }

    private final void g(View view) {
    }

    private final void h(View view) {
    }

    @Override // defpackage.o6c
    public final void b(View view) {
        int i = this.a;
    }

    @Override // defpackage.o6c
    public final void d(View view) {
        er7 er7Var;
        switch (this.a) {
            case 0:
                er7 er7Var2 = ((KeyboardStickersWidget) this.b).c;
                if (er7Var2 != null) {
                    gr7 gr7Var = view instanceof gr7 ? (gr7) view : null;
                    if (gr7Var != null) {
                        gr7Var.b(er7Var2);
                    }
                    cqf cqfVar = view instanceof cqf ? (cqf) view : null;
                    if (cqfVar != null) {
                        cqfVar.b(er7Var2);
                        break;
                    }
                }
                break;
            case 1:
                sn8 sn8Var = view instanceof sn8 ? (sn8) view : null;
                View contentView$message_list_release = sn8Var != null ? sn8Var.getContentView$message_list_release() : null;
                if ((contentView$message_list_release instanceof itd) && (er7Var = ((MessagesListWidget) this.b).M0) != null) {
                    ((itd) contentView$message_list_release).b(er7Var);
                    break;
                }
                break;
            case 2:
                er7 er7Var3 = ((StickerSetBottomSheet) this.b).y0;
                if (er7Var3 != null) {
                    gr7 gr7Var2 = view instanceof gr7 ? (gr7) view : null;
                    if (gr7Var2 != null) {
                        gr7Var2.b(er7Var3);
                    }
                    cqf cqfVar2 = view instanceof cqf ? (cqf) view : null;
                    if (cqfVar2 != null) {
                        cqfVar2.b(er7Var3);
                        break;
                    }
                }
                break;
            case 3:
                gr7 gr7Var3 = view instanceof gr7 ? (gr7) view : null;
                StickersScreen stickersScreen = (StickersScreen) this.b;
                if (gr7Var3 != null) {
                    gr7Var3.b(stickersScreen.x0);
                }
                cqf cqfVar3 = view instanceof cqf ? (cqf) view : null;
                if (cqfVar3 != null) {
                    cqfVar3.b(stickersScreen.x0);
                    break;
                }
                break;
            case 4:
                gr7 gr7Var4 = view instanceof gr7 ? (gr7) view : null;
                StickersSearchScreen stickersSearchScreen = (StickersSearchScreen) this.b;
                if (gr7Var4 != null) {
                    gr7Var4.b(stickersSearchScreen.o);
                }
                cqf cqfVar4 = view instanceof cqf ? (cqf) view : null;
                if (cqfVar4 != null) {
                    cqfVar4.b(stickersSearchScreen.o);
                    break;
                }
                break;
            default:
                gr7 gr7Var5 = view instanceof gr7 ? (gr7) view : null;
                er7 er7Var4 = (er7) this.b;
                if (gr7Var5 != null) {
                    gr7Var5.b(er7Var4);
                }
                cqf cqfVar5 = view instanceof cqf ? (cqf) view : null;
                if (cqfVar5 != null) {
                    cqfVar5.b(er7Var4);
                    break;
                }
                break;
        }
    }
}
