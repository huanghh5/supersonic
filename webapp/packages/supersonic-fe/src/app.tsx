import RightContent from '@/components/RightContent';
import { Space, Spin, ConfigProvider } from 'antd';
import ScaleLoader from 'react-spinners/ScaleLoader';
import { history, RunTimeLayoutConfig } from '@umijs/max';
import defaultSettings from '../config/defaultSettings';
import settings from '../config/themeSettings';
import { queryCurrentUser } from './services/user';
import { deleteUrlQuery, isMobile, getToken } from '@/utils/utils';
import { publicPath } from '../config/defaultSettings';
import type { DefaultSetting } from '../config/defaultSettings';
import { Copilot } from 'supersonic-chat-sdk';
import { configProviderTheme } from '../config/themeSettings';
export { request } from './services/request';
import { BASE_TITLE } from '@/common/constants';
import { ROUTE_AUTH_CODES } from '../config/routes';
import AppPage from './pages/index';

const replaceRoute = '/';

const getRunningEnv = async () => {
  try {
    const response = await fetch(`${publicPath}supersonic.config.json`);
    const config = await response.json();
    return config;
  } catch (error) {
    console.warn('无法获取配置文件: 运行时环境将以semantic启动');
  }
};

Spin.setDefaultIndicator(
  <ScaleLoader color={settings['primary-color']} height={25} width={2} radius={2} margin={2} />,
);

const getAuthCodes = (params: any) => {
  const { currentUser } = params;
  const codes = [];
  if (currentUser?.superAdmin) {
    codes.push(ROUTE_AUTH_CODES.SYSTEM_ADMIN);
  }
  return codes;
};

export async function getInitialState(): Promise<{
  settings?: DefaultSetting;
  currentUser?: API.CurrentUser;
  fetchUserInfo?: () => Promise<API.CurrentUser | undefined>;
  codeList?: string[];
  authCodes?: string[];
}> {
  const fetchUserInfo = async () => {
    try {
      const { code, data } = await queryCurrentUser();
      if (code === 200) {
        return { ...data, staffName: data.staffName || data.name };
      }
    } catch (error) {}
    return undefined;
  };

  let currentUser: any;
  if (!window.location.pathname.includes('login')) {
    currentUser = await fetchUserInfo();
  }

  if (currentUser) {
    localStorage.setItem('user', currentUser.staffName);
    if (currentUser.orgName) {
      localStorage.setItem('organization', currentUser.orgName);
    }
  }

  const authCodes = getAuthCodes({
    currentUser,
  });

  return {
    fetchUserInfo,
    currentUser,
    settings: defaultSettings,
    authCodes,
  };
}

// export async function patchRoutes({ routes }) {
//   const config = await getRunningEnv();
//   if (config && config.env) {
//     window.RUNNING_ENV = config.env;
//     const { env } = config;
//     const target = routes[0].routes;
//     if (env) {
//       const envRoutes = traverseRoutes(target, env);
//       // 清空原本route;
//       target.splice(0, 99);
//       // 写入根据环境转换过的的route
//       target.push(...envRoutes);
//     }
//   } else {
//     const target = routes[0].routes;
//     // start-standalone模式不存在env，在此模式下不显示chatSetting
//     const envRoutes = target.filter((item: any) => {
//       return !['chatSetting'].includes(item.name);
//     });
//     target.splice(0, 99);
//     target.push(...envRoutes);
//   }
// }

export function onRouteChange() {
  setTimeout(() => {
    let title = window.document.title;
    if (!title.toLowerCase().endsWith(BASE_TITLE.toLowerCase())) {
      window.document.title = `${title}-${BASE_TITLE}`;
    }
  }, 100);
}

export const layout: RunTimeLayoutConfig = (params) => {
  const { initialState } = params as any;
  return {
    onMenuHeaderClick: (e) => {
      e.preventDefault();
      history.push(replaceRoute);
    },
    logo: (
      <Space>
        <svg viewBox="0 0 1024 1024" width="30" height="30" style={{ marginTop: 8 }} xmlns="http://www.w3.org/2000/svg">
          <path d="M483.207529 0a137.517176 137.517176 0 0 1 42.88753 268.167529l-0.120471 47.405177h115.049412c123.663059 0 234.315294 77.101176 277.082353 193.174588a42.767059 42.767059 0 1 1-80.293647 29.635765 209.799529 209.799529 0 0 0-196.848941-137.155765H325.391059a209.739294 209.739294 0 0 0-209.739294 209.618824v63.186823a209.739294 209.739294 0 0 0 209.739294 209.739294h315.632941a42.767059 42.767059 0 1 1 0 85.534118h-315.632941A295.273412 295.273412 0 0 1 30.117647 674.032941V610.785882a295.273412 295.273412 0 0 1 295.273412-295.152941h115.049412v-47.465412A137.517176 137.517176 0 0 1 483.147294 0z m349.906824 642.349176c7.469176 1.204706 13.251765 7.047529 14.456471 14.456471a151.672471 151.672471 0 0 0 113.121882 123.602824l13.191529 2.650353a17.408 17.408 0 0 1 0 34.394352c-60.235294 9.456941-108.905412 54.031059-123.663059 113.121883l-2.650352 13.191529a17.408 17.408 0 0 1-34.394353 0 151.672471 151.672471 0 0 0-113.121883-123.663059l-13.071059-2.650353a17.408 17.408 0 0 1 0-34.394352 151.672471 151.672471 0 0 0 123.542589-113.121883l2.650353-13.071059a17.408 17.408 0 0 1 19.937882-14.45647z m-507.723294-94.569411a63.126588 63.126588 0 1 1 4.21647 126.253176 63.126588 63.126588 0 0 1-4.21647-126.253176z m315.632941 0a63.126588 63.126588 0 1 1 4.156235 126.253176 63.126588 63.126588 0 0 1-4.21647-126.253176z m-157.816471-462.185412a51.922824 51.922824 0 1 0 0 103.845647 51.922824 51.922824 0 0 0 0-103.845647z" fill="#1296db" />
        </svg>
        <div className="logo" style={{ position: 'relative', top: '-2px', color: '#1296db' }}>
          VeraBI
        </div>
      </Space>
    ),
    contentStyle: { ...(initialState?.contentStyle || {}) },
    rightContentRender: () => <RightContent />,
    disableContentMargin: true,
    // menuHeaderRender: undefined,
    childrenRender: (dom) => {
      return (
        <ConfigProvider theme={configProviderTheme}>
          <div
            style={{
              height: location.pathname.includes('chat') ? 'calc(100vh - 56px)' : undefined,
            }}
          >
            {/* <AppPage dom={dom} /> */}
            {dom}
            {history.location.pathname !== '/chat' && !isMobile && (
              <Copilot token={getToken() || ''} isDeveloper />
            )}
          </div>
        </ConfigProvider>
      );
    },
    ...initialState?.settings,
  };
};
