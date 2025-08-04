package defpackage;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import one.me.keyboardmedia.emoji.KeyboardEmojiWidget;
import one.me.keyboardmedia.stickers.KeyboardStickersWidget;
import one.me.profile.screens.media.ChatMediaListWidget;

/* loaded from: classes2.dex */
public final class rd2 extends lx3 {
    public static final y76 F0 = new y76(8);
    public final /* synthetic */ int A0 = 0;
    public final long B0;
    public List C0;
    public final Object D0;
    public final Object E0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rd2(rr3 rr3Var, long j) {
        super(rr3Var, 1);
        y76 y76Var = F0;
        this.D0 = rr3Var;
        this.B0 = j;
        this.E0 = y76Var;
        this.C0 = o23.s0(ie2.o);
    }

    @Override // defpackage.lx3
    public final void E(sgc sgcVar, int i) {
        rr3 rr3Var;
        switch (this.A0) {
            case 0:
                if (sgcVar.n()) {
                    return;
                }
                ie2 ie2Var = (ie2) this.C0.get(i);
                ((y76) this.E0).getClass();
                ChatMediaListWidget chatMediaListWidget = new ChatMediaListWidget(this.B0, ie2Var);
                chatMediaListWidget.setTargetController((rr3) this.D0);
                chatMediaListWidget.setRetainViewMode(qr3.b);
                sgcVar.R(new vgc(chatMediaListWidget, null, null, null, false, -1));
                return;
            default:
                if (!sgcVar.n() && i >= 0 && i <= p23.A(this.C0)) {
                    int i2 = c87.$EnumSwitchMapping$0[((l87) this.C0.get(i)).ordinal()];
                    qr3 qr3Var = qr3.b;
                    String str = (String) this.E0;
                    if (i2 == 1) {
                        KeyboardStickersWidget keyboardStickersWidget = new KeyboardStickersWidget(this.B0, str, null);
                        keyboardStickersWidget.c = (er7) this.D0;
                        keyboardStickersWidget.setRetainViewMode(qr3Var);
                        rr3Var = keyboardStickersWidget;
                    } else if (i2 == 2) {
                        rr3 keyboardEmojiWidget = new KeyboardEmojiWidget(str, null);
                        keyboardEmojiWidget.setRetainViewMode(qr3Var);
                        rr3Var = keyboardEmojiWidget;
                    } else {
                        if (i2 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        rr3Var = null;
                    }
                    if (rr3Var == null) {
                        return;
                    }
                    sgcVar.R(new vgc(rr3Var, null, null, null, false, -1));
                    return;
                }
                return;
        }
    }

    @Override // defpackage.f6c
    public final int j() {
        switch (this.A0) {
        }
        return this.C0.size();
    }

    @Override // defpackage.lx3, defpackage.f6c
    public final long k(int i) {
        switch (this.A0) {
            case 0:
                return ((ie2) this.C0.get(i)).ordinal();
            default:
                return ((l87) this.C0.get(i)).c;
        }
    }

    public rd2(rr3 rr3Var, er7 er7Var, long j, String str) {
        super(rr3Var, 1);
        this.D0 = er7Var;
        this.B0 = j;
        this.E0 = str;
        this.C0 = hw4.a;
    }
}
