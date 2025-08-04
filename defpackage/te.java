package defpackage;

import android.graphics.Bitmap;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.KeyEvent;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public final class te implements of3 {
    public static final le4 Y = new le4();
    public final Object X;
    public final boolean a;
    public final Object b;
    public Object c;
    public Object o;

    public /* synthetic */ te(Object obj, Object obj2, Object obj3, Object obj4, boolean z) {
        this.b = obj;
        this.c = obj2;
        this.o = obj3;
        this.X = obj4;
        this.a = z;
    }

    public static boolean a(Editable editable, KeyEvent keyEvent, boolean z) {
        ite[] iteVarArr;
        if (!KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (iteVarArr = (ite[]) editable.getSpans(selectionStart, selectionEnd, ite.class)) != null && iteVarArr.length > 0) {
            for (ite iteVar : iteVarArr) {
                int spanStart = editable.getSpanStart(iteVar);
                int spanEnd = editable.getSpanEnd(iteVar);
                if ((z && spanStart == selectionStart) || ((!z && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        if (charSequence.length() == 0 || charSequence.equals((CharSequence) this.b)) {
            return;
        }
        ((sw8) this.c).a((i22) this.o, (xm8) this.X, charSequence, this.a);
    }

    public boolean b(CharSequence charSequence, int i, int i2, hte hteVar) {
        if ((hteVar.c & 3) == 0) {
            mt4 mt4Var = (mt4) this.o;
            g39 g39VarC = hteVar.c();
            int iA = g39VarC.a(8);
            if (iA != 0) {
                ((ByteBuffer) g39VarC.o).getShort(iA + g39VarC.a);
            }
            w74 w74Var = (w74) mt4Var;
            w74Var.getClass();
            ThreadLocal threadLocal = w74.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = w74Var.a;
            String string = sb.toString();
            int i3 = via.a;
            boolean zA = uia.a(textPaint, string);
            int i4 = hteVar.c & 4;
            hteVar.c = zA ? i4 | 2 : i4 | 1;
        }
        return (hteVar.c & 3) == 2;
    }

    public Object c(CharSequence charSequence, int i, int i2, int i3, boolean z, ru4 ru4Var) {
        int i4;
        char c;
        tu4 tu4Var = new tu4(((o39) this.c).c, this.a, (int[]) this.X);
        int iCodePointAt = Character.codePointAt(charSequence, i);
        boolean zN = true;
        int i5 = 0;
        int iCharCount = i;
        loop0: while (true) {
            i4 = iCharCount;
            while (iCharCount < i2 && i5 < i3 && zN) {
                SparseArray sparseArray = tu4Var.c.a;
                n39 n39Var = sparseArray == null ? null : (n39) sparseArray.get(iCodePointAt);
                if (tu4Var.a == 2) {
                    if (n39Var != null) {
                        tu4Var.c = n39Var;
                        tu4Var.f++;
                    } else {
                        if (iCodePointAt == 65038) {
                            tu4Var.a();
                        } else if (iCodePointAt != 65039) {
                            n39 n39Var2 = tu4Var.c;
                            if (n39Var2.b != null) {
                                if (tu4Var.f != 1) {
                                    tu4Var.d = n39Var2;
                                    tu4Var.a();
                                } else if (tu4Var.b()) {
                                    tu4Var.d = tu4Var.c;
                                    tu4Var.a();
                                } else {
                                    tu4Var.a();
                                }
                                c = 3;
                            } else {
                                tu4Var.a();
                            }
                        }
                        c = 1;
                    }
                    c = 2;
                } else if (n39Var == null) {
                    tu4Var.a();
                    c = 1;
                } else {
                    tu4Var.a = 2;
                    tu4Var.c = n39Var;
                    tu4Var.f = 1;
                    c = 2;
                }
                tu4Var.e = iCodePointAt;
                if (c == 1) {
                    iCharCount = Character.charCount(Character.codePointAt(charSequence, i4)) + i4;
                    if (iCharCount < i2) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                    }
                } else if (c == 2) {
                    int iCharCount2 = Character.charCount(iCodePointAt) + iCharCount;
                    if (iCharCount2 < i2) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
                    }
                    iCharCount = iCharCount2;
                } else if (c == 3) {
                    if (z || !b(charSequence, i4, iCharCount, tu4Var.d.b)) {
                        zN = ru4Var.n(charSequence, i4, iCharCount, tu4Var.d.b);
                        i5++;
                    }
                }
            }
            break loop0;
        }
        if (tu4Var.a == 2 && tu4Var.c.b != null && ((tu4Var.f > 1 || tu4Var.b()) && i5 < i3 && zN && (z || !b(charSequence, i4, iCharCount, tu4Var.c.b)))) {
            ru4Var.n(charSequence, i4, iCharCount, tu4Var.c.b);
        }
        return ru4Var.h();
    }

    public boolean d(Bitmap bitmap, int i) {
        try {
            ((e06) this.o).t(bitmap, i);
            return true;
        } catch (IllegalStateException e) {
            if (!m75.a.i(6)) {
                return false;
            }
            m75.a.e(te.class.getSimpleName(), "Rendering of frame unsuccessful. Frame number: " + i, e);
            return false;
        }
    }

    public te(rm0 rm0Var, ue ueVar, boolean z) {
        this.b = rm0Var;
        this.c = ueVar;
        this.a = z;
        e3 e3Var = new e3(this);
        this.X = e3Var;
        this.o = new e06(ueVar, z, e3Var);
    }

    public te(o39 o39Var, qr4 qr4Var, mt4 mt4Var, boolean z, int[] iArr, Set set) {
        this.b = qr4Var;
        this.c = o39Var;
        this.o = mt4Var;
        this.a = z;
        this.X = iArr;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr2 = (int[]) it.next();
            String str = new String(iArr2, 0, iArr2.length);
            c(str, 0, str.length(), 1, true, new su4(str));
        }
    }
}
