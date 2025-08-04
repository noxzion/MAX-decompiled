package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import one.me.chats.picker.AbstractPickerScreen;
import one.me.chats.picker.PickerChatController;
import one.me.devmenu.logsviewer.LogsViewerScreen;
import one.me.devmenu.server.ServerHostBottomSheet;
import one.me.devmenu.server.ServerPortBottomSheet;
import one.me.devmenu.utils.LongValueBottomSheet;
import one.me.sdk.messagewrite.markdown.AddLinkBottomSheet;
import one.me.sdk.uikit.common.button.OneMeButton;
import ru.ok.messages.media.mediabar.ActLocalMedias;
import ru.ok.messages.media.mediabar.MediaBarPreviewLayout;

/* loaded from: classes.dex */
public final class z2 implements TextWatcher {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z2(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    private final void a(Editable editable) {
    }

    private final void b(Editable editable) {
    }

    private final void c(Editable editable) {
    }

    private final void d(Editable editable) {
    }

    private final void e(Editable editable) {
    }

    private final void f(Editable editable) {
    }

    private final void g(Editable editable) {
    }

    private final void h(Editable editable) {
    }

    private final void i(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void j(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void k(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void l(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void m(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void n(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void o(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void p(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void q(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void r(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void s(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void t(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void u(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void v(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void w(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void x(int i, int i2, int i3, CharSequence charSequence) {
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        Object obj = this.b;
        switch (this.a) {
            case 1:
                k77[] k77VarArr = AddLinkBottomSheet.A0;
                AddLinkBottomSheet addLinkBottomSheet = (AddLinkBottomSheet) obj;
                addLinkBottomSheet.getClass();
                ((OneMeButton) addLinkBottomSheet.y0.T0(addLinkBottomSheet, AddLinkBottomSheet.A0[2])).setEnabled((editable == null || editable.length() == 0 || p0e.J(editable, "https://")) ? false : true);
                break;
            case 4:
                MediaBarPreviewLayout mediaBarPreviewLayout = (MediaBarPreviewLayout) obj;
                lz7 lz7Var = mediaBarPreviewLayout.X0;
                if (lz7Var != null && editable != null) {
                    ((ActLocalMedias) lz7Var).l0().f.k = editable;
                }
                if (mediaBarPreviewLayout.b1) {
                    mediaBarPreviewLayout.B(mediaBarPreviewLayout.V0.f.b() > 0);
                    break;
                }
                break;
            case 6:
                raa raaVar = (raa) obj;
                raaVar.o = editable;
                t97 t97Var = raaVar.J0;
                if (t97Var.a()) {
                    ((View) t97Var.getValue()).setVisibility(true ^ (editable == null || editable.length() == 0) ? 0 : 8);
                }
                oaa oaaVar = raaVar.y0;
                if (oaaVar != null) {
                    oaaVar.I(editable);
                    break;
                }
                break;
            case 7:
                CharSequence charSequenceSubSequence = editable != null ? editable.subSequence(0, editable.length()) : null;
                if (charSequenceSubSequence == null) {
                    charSequenceSubSequence = "";
                }
                ((u16) obj).invoke(charSequenceSubSequence);
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        int i4 = this.a;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        v3a v3aVar;
        String str;
        String strE;
        Object obj = this.b;
        switch (this.a) {
            case 0:
                wra wraVarU0 = ((AbstractPickerScreen) obj).u0();
                String string = charSequence != null ? charSequence.toString() : null;
                wraVarU0.getClass();
                wraVarU0.x0.m(null, string != null ? string : "");
                break;
            case 1:
                break;
            case 2:
                k77[] k77VarArr = LogsViewerScreen.Y;
                kq7 kq7VarL0 = ((LogsViewerScreen) obj).l0();
                if (charSequence != null) {
                    kq7VarL0.getClass();
                    if (!h0e.c0(charSequence)) {
                        kq7VarL0.x0.o1(kq7VarL0, kq7.z0[0], xs7.D(kq7VarL0.a, ((n3a) kq7VarL0.c).b(), ru3.b, new jq7(kq7VarL0, charSequence, null)));
                        kq7VarL0.q();
                        break;
                    }
                }
                kq7VarL0.getClass();
                kq7VarL0.x0.o1(kq7VarL0, kq7.z0[0], null);
                kq7VarL0.w0.m(null, hw4.a);
                break;
            case 3:
                k77[] k77VarArr2 = LongValueBottomSheet.H0;
                LongValueBottomSheet longValueBottomSheet = (LongValueBottomSheet) obj;
                longValueBottomSheet.getClass();
                ((OneMeButton) longValueBottomSheet.G0.T0(longValueBottomSheet, LongValueBottomSheet.H0[4])).setEnabled(!(charSequence == null || charSequence.length() == 0));
                break;
            case 4:
                break;
            case 5:
                if (i3 > 1) {
                    y7a y7aVar = (y7a) obj;
                    if (!y7aVar.w0 && (v3aVar = y7aVar.c) != null && (str = v3aVar.a) != null) {
                        String strValueOf = String.valueOf(charSequence);
                        x7a phoneFormatterProvider = y7aVar.getPhoneFormatterProvider();
                        if (phoneFormatterProvider != null && (strE = phoneFormatterProvider.e(str, strValueOf)) != null) {
                            strValueOf = strE;
                        }
                        EditText editText = y7aVar.A0;
                        editText.removeTextChangedListener(y7aVar.B0);
                        y7aVar.setText(strValueOf);
                        editText.addTextChangedListener(y7aVar.B0);
                        break;
                    }
                }
                break;
            case 6:
            case 7:
                break;
            case 8:
                k77[] k77VarArr3 = PickerChatController.F0;
                xra xraVarO0 = ((PickerChatController) obj).o0();
                String string2 = charSequence != null ? charSequence.toString() : null;
                xraVarO0.H0.m(null, string2 != null ? string2 : "");
                break;
            case 9:
                ((tsc) obj).onTextChanged(charSequence);
                break;
            case 10:
                k77[] k77VarArr4 = ServerHostBottomSheet.K0;
                ServerHostBottomSheet serverHostBottomSheet = (ServerHostBottomSheet) obj;
                serverHostBottomSheet.getClass();
                ((OneMeButton) serverHostBottomSheet.J0.T0(serverHostBottomSheet, ServerHostBottomSheet.K0[4])).setEnabled(!(charSequence == null || charSequence.length() == 0));
                break;
            default:
                k77[] k77VarArr5 = ServerPortBottomSheet.F0;
                ServerPortBottomSheet serverPortBottomSheet = (ServerPortBottomSheet) obj;
                serverPortBottomSheet.getClass();
                ((OneMeButton) serverPortBottomSheet.E0.T0(serverPortBottomSheet, ServerPortBottomSheet.F0[1])).setEnabled(!(charSequence == null || charSequence.length() == 0));
                break;
        }
    }
}
