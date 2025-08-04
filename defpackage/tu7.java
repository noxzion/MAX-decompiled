package defpackage;

import android.R;
import android.content.res.Resources;
import android.text.Editable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.EditText;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.NoSuchElementException;
import one.me.sdk.messagewrite.MessageWriteWidget;

/* loaded from: classes2.dex */
public final class tu7 implements ActionMode.Callback {
    public final EditText a;
    public final c9 b;
    public final HashSet c = new HashSet();

    public tu7(EditText editText, c9 c9Var) {
        this.a = editText;
        this.b = c9Var;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        EditText editText = this.a;
        int selectionStart = editText.getSelectionStart();
        int selectionEnd = editText.getSelectionEnd();
        Editable text = editText.getText();
        int i = 0;
        if (text != null && text.length() != 0) {
            int itemId = menuItem.getItemId();
            if (itemId == arb.markdown_bold) {
                mt0.A(text, selectionStart, selectionEnd, false, new so0(0));
                actionMode.finish();
                return true;
            }
            if (itemId == arb.markdown_italic) {
                mt0.A(text, selectionStart, selectionEnd, false, new so0(1));
                actionMode.finish();
                return true;
            }
            if (itemId == arb.markdown_underline) {
                mt0.A(text, selectionStart, selectionEnd, true, new wzd(1));
                actionMode.finish();
                return true;
            }
            if (itemId == arb.markdown_mono) {
                mt0.A(text, selectionStart, selectionEnd, true, new a69());
                actionMode.finish();
                return true;
            }
            if (itemId == arb.markdown_strikethrough) {
                mt0.A(text, selectionStart, selectionEnd, true, new wzd(0));
                actionMode.finish();
                return true;
            }
            if (itemId == arb.markdown_code) {
                mt0.A(text, selectionStart, selectionEnd, false, new j13());
                actionMode.finish();
                return true;
            }
            if (itemId == arb.markdown_link) {
                c9 c9Var = this.b;
                if (c9Var != null) {
                    lf7[] lf7VarArr = (lf7[]) text.getSpans(selectionStart, selectionEnd, lf7.class);
                    if (lf7VarArr != null && lf7VarArr.length != 0) {
                        while (true) {
                            if (i >= lf7VarArr.length) {
                                k77[] k77VarArr = MessageWriteWidget.J0;
                                vu7 vu7Var = (vu7) ((MessageWriteWidget) c9Var.b).c.getValue();
                                vu7Var.getClass();
                                taf.o(vu7Var.c, new aa(selectionStart, selectionEnd, null));
                                break;
                            }
                            int i2 = i + 1;
                            try {
                                lf7 lf7Var = lf7VarArr[i];
                                int spanStart = text.getSpanStart(lf7Var);
                                int spanEnd = text.getSpanEnd(lf7Var);
                                if (spanStart == selectionStart && spanEnd == selectionEnd) {
                                    String str = lf7Var.b;
                                    k77[] k77VarArr2 = MessageWriteWidget.J0;
                                    vu7 vu7Var2 = (vu7) ((MessageWriteWidget) c9Var.b).c.getValue();
                                    vu7Var2.getClass();
                                    taf.o(vu7Var2.c, new aa(selectionStart, selectionEnd, str));
                                    break;
                                }
                                i = i2;
                            } catch (ArrayIndexOutOfBoundsException e) {
                                throw new NoSuchElementException(e.getMessage());
                            }
                        }
                    } else {
                        k77[] k77VarArr3 = MessageWriteWidget.J0;
                        vu7 vu7Var3 = (vu7) ((MessageWriteWidget) c9Var.b).c.getValue();
                        vu7Var3.getClass();
                        taf.o(vu7Var3.c, new aa(selectionStart, selectionEnd, null));
                    }
                }
                return true;
            }
            if (itemId == arb.markdown_heading) {
                mt0.A(text, selectionStart, selectionEnd, true, new af6());
                actionMode.finish();
                return true;
            }
            if (itemId == arb.markdown_regular) {
                uu7[] uu7VarArr = (uu7[]) text.getSpans(selectionStart, selectionEnd, uu7.class);
                if (uu7VarArr.length != 0) {
                    int length = uu7VarArr.length;
                    while (i < length) {
                        mt0.B(text, uu7VarArr[i], selectionStart, selectionEnd);
                        i++;
                    }
                }
                actionMode.finish();
                return true;
            }
            if (itemId != 16908320 && itemId != 16908321) {
                udd.q("tu7", String.format(Locale.ENGLISH, "Unidentified item with id = %d", Arrays.copyOf(new Object[]{Integer.valueOf(menuItem.getItemId())}, 1)));
            }
        }
        return false;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) throws Resources.NotFoundException {
        HashSet hashSet = this.c;
        hashSet.clear();
        hashSet.add(Integer.valueOf(R.id.cut));
        hashSet.add(Integer.valueOf(R.id.copy));
        pu7.c.getClass();
        for (pu7 pu7Var : pu7.X) {
            int i = pu7Var.a;
            menu.add(arb.markdown_group, i, 0, this.a.getResources().getString(pu7Var.b)).setShowAsAction(0);
            hashSet.add(Integer.valueOf(i));
        }
        return true;
    }

    @Override // android.view.ActionMode.Callback
    public final void onDestroyActionMode(ActionMode actionMode) {
        this.c.clear();
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        rg5 rg5Var = new rg5(myc.L(new es(5, menu), new gw2(28, this)));
        while (rg5Var.hasNext()) {
            menu.removeItem(((MenuItem) rg5Var.next()).getItemId());
        }
        return true;
    }
}
