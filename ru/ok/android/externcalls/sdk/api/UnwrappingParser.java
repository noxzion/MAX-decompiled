package ru.ok.android.externcalls.sdk.api;

import defpackage.h67;
import defpackage.m67;
import defpackage.wn6;
import java.io.IOException;
import ru.ok.android.api.json.JsonParseException;

/* loaded from: classes2.dex */
public final class UnwrappingParser<T> implements h67 {
    private final String fieldName;
    private final h67 valueParser;

    public UnwrappingParser(String str, h67 h67Var) {
        this.fieldName = str;
        this.valueParser = h67Var;
    }

    @Override // defpackage.h67
    public T parse(m67 m67Var) throws JsonParseException, IOException {
        m67Var.s();
        T t = null;
        while (m67Var.hasNext()) {
            if (this.fieldName.equals(m67Var.T())) {
                t = (T) this.valueParser.parse(m67Var);
            }
        }
        m67Var.q();
        if (t != null) {
            return t;
        }
        throw new JsonParseException(wn6.l(new StringBuilder("\""), this.fieldName, "\" not found"));
    }
}
