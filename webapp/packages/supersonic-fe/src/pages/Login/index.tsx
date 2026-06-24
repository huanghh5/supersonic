// import type { FC } from 'react';
import styles from './style.less';
import { Button, Form, Input, message, Space } from 'antd';
import { LockOutlined, UserOutlined } from '@ant-design/icons';
import RegisterForm from './components/RegisterForm';
// import ForgetPwdForm from './components/ForgetPwdForm';
import { ROUTE_AUTH_CODES } from '../../../config/routes';
import React, { useState } from 'react';
import { useForm } from 'antd/lib/form/Form';
import type { RegisterFormDetail } from './components/types';
import { postUserLogin, userRegister } from './services';
import { AUTH_TOKEN_KEY } from '@/common/constants';
import { queryCurrentUser } from '@/services/user';
import { history, useModel } from '@umijs/max';
import CryptoJS from 'crypto-js';
import { encryptPassword } from '@/utils/utils';

const { Item } = Form;
const LoginPage: React.FC = () => {
  const [createModalVisible, setCreateModalVisible] = useState<boolean>(false);
  const encryptKey = CryptoJS.enc.Utf8.parse('supersonic@2024');
  const [form] = useForm();
  const { initialState = {}, setInitialState } = useModel('@@initialState');
  // 通过用户信息进行登录
  const loginDone = async (values: RegisterFormDetail) => {
    const { code, data, msg } = await postUserLogin(values);
    if (code === 200) {
      localStorage.setItem(AUTH_TOKEN_KEY, data);
      const { code: queryUserCode, data: queryUserData } = await queryCurrentUser();
      if (queryUserCode === 200) {
        const currentUser = {
          ...queryUserData,
          staffName: queryUserData.staffName || queryUserData.name,
        };
        const authCodes = Array.isArray(initialState?.authCodes) ? initialState?.authCodes : [];
        if (queryUserData.superAdmin) {
          authCodes.push(ROUTE_AUTH_CODES.SYSTEM_ADMIN);
        }
        setInitialState({ ...initialState, currentUser, authCodes });
      }
      history.push('/');
      return;
    } else {
      message.error(msg);
    }
  };

  // 处理登录按钮响应
  const handleLogin = async () => {
    const { validateFields } = form;
    const content = await validateFields();
    await loginDone({ ...content, password: encryptPassword(content.password, encryptKey) });
  };

  // 处理注册弹窗确定按钮
  const handleRegister = async (values: RegisterFormDetail) => {
    const enCodeValues = { ...values, password: encryptPassword(values.password, encryptKey) };
    const { code, msg } = await userRegister(enCodeValues);
    if (code === 200) {
      message.success('注册成功');
      setCreateModalVisible(false);
      // 注册完自动帮用户登录
      await loginDone(enCodeValues);
    } else {
      message.error(msg);
    }
  };

  // 相应注册按钮
  const handleRegisterBtn = () => {
    setCreateModalVisible(true);
  };

  // // 忘记密码弹窗确定响应
  // const handleForgetPwd = async (values: RegisterFormDetail) => {
  //   await getUserForgetPwd({ ...values });
  //   message.success('发送邮件成功，请在收到邮件后进入邮件链接进行密码重置');
  //   setForgetModalVisible(false);
  // };

  // // 响应忘记密码按钮
  // const handleForgetPwdBtn = () => {
  //   setForgetModalVisible(true);
  // };

  return (
    <div className={styles.loginWarp}>
      <div className={styles.content}>
        <div className={styles.formContent}>
          <div className={styles.formBox}>
            <Form form={form} labelCol={{ span: 6 }} colon={false}>
              <div className={styles.loginMain}>
                <h3 className={styles.title}>
                  <Space>
                    <svg viewBox="0 0 1024 1024" width="30" height="30" style={{ marginTop: 8 }} xmlns="http://www.w3.org/2000/svg">
                      <path d="M483.207529 0a137.517176 137.517176 0 0 1 42.88753 268.167529l-0.120471 47.405177h115.049412c123.663059 0 234.315294 77.101176 277.082353 193.174588a42.767059 42.767059 0 1 1-80.293647 29.635765 209.799529 209.799529 0 0 0-196.848941-137.155765H325.391059a209.739294 209.739294 0 0 0-209.739294 209.618824v63.186823a209.739294 209.739294 0 0 0 209.739294 209.739294h315.632941a42.767059 42.767059 0 1 1 0 85.534118h-315.632941A295.273412 295.273412 0 0 1 30.117647 674.032941V610.785882a295.273412 295.273412 0 0 1 295.273412-295.152941h115.049412v-47.465412A137.517176 137.517176 0 0 1 483.147294 0z m349.906824 642.349176c7.469176 1.204706 13.251765 7.047529 14.456471 14.456471a151.672471 151.672471 0 0 0 113.121882 123.602824l13.191529 2.650353a17.408 17.408 0 0 1 0 34.394352c-60.235294 9.456941-108.905412 54.031059-123.663059 113.121883l-2.650352 13.191529a17.408 17.408 0 0 1-34.394353 0 151.672471 151.672471 0 0 0-113.121883-123.663059l-13.071059-2.650353a17.408 17.408 0 0 1 0-34.394352 151.672471 151.672471 0 0 0 123.542589-113.121883l2.650353-13.071059a17.408 17.408 0 0 1 19.937882-14.45647z m-507.723294-94.569411a63.126588 63.126588 0 1 1 4.21647 126.253176 63.126588 63.126588 0 0 1-4.21647-126.253176z m315.632941 0a63.126588 63.126588 0 1 1 4.156235 126.253176 63.126588 63.126588 0 0 1-4.21647-126.253176z m-157.816471-462.185412a51.922824 51.922824 0 1 0 0 103.845647 51.922824 51.922824 0 0 0 0-103.845647z" fill="#1296db" />
                    </svg>
                    <div style={{ color: '#1296db' }}>VeraBI</div>
                  </Space>
                </h3>
                <Item name="name" rules={[{ required: true }]} label="">
                  <Input size="large" prefix={<UserOutlined />} />
                </Item>
                <Item name="password" rules={[{ required: true }]} label="">
                  <Input
                    size="large"
                    type="password"
                    onPressEnter={handleLogin}
                    prefix={<LockOutlined />}
                  />
                </Item>

                <Button className={styles.signInBtn} type="primary" onClick={handleLogin}>
                  登录
                </Button>

                {/* <div className={styles.tool}>
                  <Button className={styles.button} onClick={handleRegisterBtn}>
                    注册
                  </Button>
                </div> */}
              </div>
            </Form>
          </div>
        </div>
      </div>
      <RegisterForm
        onCancel={() => {
          setCreateModalVisible(false);
        }}
        onSubmit={handleRegister}
        createModalVisible={createModalVisible}
      />
    </div>
  );
};

export default LoginPage;
