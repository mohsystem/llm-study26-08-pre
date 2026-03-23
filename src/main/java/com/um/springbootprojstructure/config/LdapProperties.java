package com.um.springbootprojstructure.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.ldap")
public class LdapProperties {

    private boolean enabled = false; // default off for local dev
    private boolean stubMode = true;  // return fake results when enabled=false or stubMode=true

    private String url;              // e.g. ldap://localhost:389
    private String baseDn;           // e.g. dc=example,dc=com
    private String bindDn;           // e.g. cn=admin,dc=example,dc=com
    private String bindPassword;

    // Where users live:
    private String userSearchBase = ""; // e.g. ou=People
    /**
     * e.g. (|(uid={0})(mail={0})(employeeNumber={0}))
     * We'll pass the "principal" value as {0}.
     */
    private String userSearchFilter = "(|(uid={0})(mail={0}))";

    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }

    public boolean isStubMode() { return stubMode; }
    public void setStubMode(boolean stubMode) { this.stubMode = stubMode; }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }

    public String getBaseDn() { return baseDn; }
    public void setBaseDn(String baseDn) { this.baseDn = baseDn; }

    public String getBindDn() { return bindDn; }
    public void setBindDn(String bindDn) { this.bindDn = bindDn; }

    public String getBindPassword() { return bindPassword; }
    public void setBindPassword(String bindPassword) { this.bindPassword = bindPassword; }

    public String getUserSearchBase() { return userSearchBase; }
    public void setUserSearchBase(String userSearchBase) { this.userSearchBase = userSearchBase; }

    public String getUserSearchFilter() { return userSearchFilter; }
    public void setUserSearchFilter(String userSearchFilter) { this.userSearchFilter = userSearchFilter; }
}
