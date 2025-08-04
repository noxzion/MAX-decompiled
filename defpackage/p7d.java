package defpackage;

import android.view.View;
import android.widget.EditText;
import one.me.calls.ui.bottomsheet.record.StartRecordBottomSheet;
import one.me.sdk.messagewrite.mention.SuggestionsWidget;
import one.me.sdk.uikit.common.views.OneMeDraweeView;
import one.me.settings.privacy.ui.SettingMediaScreen;
import one.me.settings.privacy.ui.SettingsPrivacyScreen;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class p7d implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ p7d(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        grd grdVar;
        Object value;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (this.a) {
            case 0:
                ((f7d) obj2).h(((e7d) obj).getItemId());
                break;
            case 1:
                k77[] k77VarArr = SettingMediaScreen.Y;
                ((SettingMediaScreen) ((e3) obj2).a).l0().s((int) ((htc) ((pg7) obj)).o);
                break;
            case 2:
                k77[] k77VarArr2 = SettingsPrivacyScreen.Z;
                t9d t9dVarL0 = ((SettingsPrivacyScreen) ((lhd) obj2).b).l0();
                t9dVarL0.getClass();
                long j = waa.i;
                long j2 = ((atc) ((pg7) obj)).o;
                if (j2 != j) {
                    if (j2 != waa.d) {
                        if (j2 != waa.b) {
                            if (j2 != waa.j) {
                                if (j2 != waa.c) {
                                    if (j2 != waa.e) {
                                        if (j2 != waa.h) {
                                            if (j2 == waa.g && t9dVarL0.s().q() && !t9dVarL0.t().a()) {
                                                t9dVarL0.w(s5d.b);
                                                break;
                                            }
                                        } else if (!((vqc) t9dVarL0.v()).t() || !t9dVarL0.s().q()) {
                                            t9dVarL0.w(v5d.i);
                                            break;
                                        } else {
                                            t9dVarL0.M0 = j2;
                                            if (!t9dVarL0.t().a()) {
                                                t9dVarL0.w(s5d.b);
                                                break;
                                            } else {
                                                t9dVarL0.w(t5d.b);
                                                break;
                                            }
                                        }
                                    } else {
                                        t9dVarL0.w(v5d.k);
                                        break;
                                    }
                                } else {
                                    c9d.c.getClass();
                                    t9dVarL0.w(new a34(":settings/blacklist"));
                                    break;
                                }
                            } else {
                                c9d.c.getClass();
                                t9dVarL0.w(new a34(":settings/webapps"));
                                break;
                            }
                        } else if (!((vqc) t9dVarL0.v()).t() || !t9dVarL0.s().q()) {
                            t9dVarL0.w(v5d.j);
                            break;
                        } else {
                            t9dVarL0.M0 = j2;
                            if (!t9dVarL0.t().a()) {
                                t9dVarL0.w(s5d.b);
                                break;
                            } else {
                                t9dVarL0.w(t5d.b);
                                break;
                            }
                        }
                    } else if (!((vqc) t9dVarL0.v()).t() || !t9dVarL0.s().q()) {
                        t9dVarL0.w(v5d.h);
                        break;
                    } else {
                        t9dVarL0.M0 = j2;
                        if (!t9dVarL0.t().a()) {
                            t9dVarL0.w(s5d.b);
                            break;
                        } else {
                            t9dVarL0.w(t5d.b);
                            break;
                        }
                    }
                } else {
                    t9dVarL0.w(v5d.f);
                    break;
                }
                break;
            case 3:
                ((rdd) obj2).N0.setProgressEnabled(true);
                ((s16) obj).invoke();
                break;
            case 4:
                rgd rgdVar = (rgd) obj2;
                rgdVar.b.invoke(Integer.valueOf(((qgd) obj).a));
                rgdVar.dismiss();
                break;
            case 5:
                k77[] k77VarArr3 = StartRecordBottomSheet.E0;
                StartRecordBottomSheet startRecordBottomSheet = (StartRecordBottomSheet) obj2;
                mqd mqdVar = (mqd) startRecordBottomSheet.D0.getValue();
                CharSequence text = ((EditText) obj).getText();
                aj1 aj1Var = mqdVar.b;
                if (text != null && h0e.c0(text) && text.length() > 0) {
                    taf.o(aj1Var.Q0, wh1.y);
                    break;
                } else {
                    if (!(!(text == null || text.length() == 0))) {
                        text = null;
                    }
                    if (text == null) {
                        y11 y11Var = ((u81) aj1Var.G0.a.getValue()).f;
                        CharSequence charSequence = y11Var != null ? y11Var.b : null;
                        if (charSequence == null) {
                            charSequence = "";
                        }
                        text = charSequence;
                    }
                    taf.o(aj1Var.Q0, new mh1(text));
                    startRecordBottomSheet.r0(true);
                    break;
                }
                break;
            case 6:
                ktd ktdVar = ((hr7) obj2).L0;
                if (ktdVar != null) {
                    ((htd) obj).t(ktdVar);
                    break;
                }
                break;
            case 7:
                dtc dtcVar = ((dud) obj2).N0;
                if (dtcVar != null) {
                    ((u16) obj).invoke(dtcVar);
                    break;
                }
                break;
            case 8:
                sud sudVar = (sud) obj2;
                ix1 ix1Var = sudVar.P0;
                if (ix1Var != null) {
                    ((OneMeDraweeView) sudVar.a).setBackground(sudVar.J0);
                    ((u16) obj).invoke(Long.valueOf(ix1Var.b.a));
                    break;
                }
                break;
            case 9:
                dtc dtcVar2 = ((swd) obj2).J0;
                if (dtcVar2 != null) {
                    ((u16) obj).invoke(dtcVar2);
                    break;
                }
                break;
            case 10:
                SuggestionsWidget suggestionsWidget = (SuggestionsWidget) ((u2e) obj2);
                e3e e3eVarA0 = suggestionsWidget.A0();
                do {
                    grdVar = e3eVarA0.M0;
                    value = grdVar.getValue();
                } while (!grdVar.b(value, (x2e) obj));
                suggestionsWidget.B0();
                break;
            case 11:
                s16 s16Var = (s16) obj2;
                if (s16Var != null) {
                    s16Var.invoke();
                }
                ((jme) obj).a();
                break;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                ((u16) obj2).invoke(((yye) obj).o);
                break;
            case 13:
                yof yofVar = ((apf) obj2).J0;
                wof wofVar = yofVar instanceof wof ? (wof) yofVar : null;
                if (wofVar != null) {
                    ((zof) obj).b(wofVar, !((z6d) wofVar.a.Z).a);
                    break;
                }
                break;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                yof yofVar2 = ((bpf) obj2).J0;
                if (yofVar2 != null) {
                    ((u16) obj).invoke(yofVar2);
                    break;
                }
                break;
            default:
                ktd ktdVar2 = ((hr7) obj2).L0;
                if (ktdVar2 != null) {
                    ((htd) obj).t(ktdVar2);
                    break;
                }
                break;
        }
    }
}
