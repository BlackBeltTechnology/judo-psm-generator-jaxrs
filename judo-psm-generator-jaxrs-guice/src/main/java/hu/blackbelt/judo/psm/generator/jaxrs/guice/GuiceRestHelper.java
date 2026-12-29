package hu.blackbelt.judo.psm.generator.jaxrs.guice;

/*-
 * #%L
 * JUDO PSM Generator Jakarta RESTful Web Services Implementation
 * %%
 * Copyright (C) 2018 - 2023 BlackBelt Technology
 * %%
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License 2.0 which is available at
 * http://www.eclipse.org/legal/epl-2.0.
 *
 * This Source Code may also be made available under the following Secondary
 * Licenses when the conditions for such availability set forth in the Eclipse
 * Public License, v. 2.0 are satisfied: GNU General Public License, version 2
 * with the GNU Classpath Exception which is
 * available at https://www.gnu.org/software/classpath/license.html.
 *
 * SPDX-License-Identifier: EPL-2.0 OR GPL-2.0 WITH Classpath-exception-2.0
 * #L%
 */

import hu.blackbelt.judo.generator.commons.StaticMethodValueResolver;
import hu.blackbelt.judo.generator.commons.ThreadLocalContextHolder;
import hu.blackbelt.judo.generator.commons.annotations.TemplateHelper;
import hu.blackbelt.judo.meta.psm.namespace.Model;
import hu.blackbelt.judo.meta.psm.namespace.NamedElement;
import org.apache.commons.lang3.StringUtils;

import static hu.blackbelt.judo.psm.generator.jaxrs.impl.JavaImplHelper.applicationImplFqName;
import static hu.blackbelt.judo.psm.generator.jaxrs.impl.JavaImplHelper.namedElementImplRestFqName;

@TemplateHelper
public class GuiceRestHelper extends StaticMethodValueResolver {

    public static synchronized String guicePackageName() {
        return (String) ThreadLocalContextHolder.getVariable("guicePrefix");
    }

    public static String guicePath() {
        return guicePackageName().replace('.', '/');
    }

    public static String guiceRestProviderModuleName(Model model) {
        return StringUtils.capitalize(model.getName()) + "RestModules";
    }

    public static String guiceProviderRestMethodName(NamedElement namedElement) {
        return "provide__" + namedElementImplRestFqName(namedElement).replace(".", "__");
    }

    public static String guiceProviderApplicationMethodName(NamedElement namedElement) {
        return "provide__" + applicationImplFqName(namedElement).replace(".", "__");
    }
}
